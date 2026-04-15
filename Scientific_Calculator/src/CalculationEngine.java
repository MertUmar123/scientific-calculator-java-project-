import java.text.*;
import java.util.*;

public class CalculationEngine {

    private final StringBuilder expr  = new StringBuilder();
    private final StringBuilder input = new StringBuilder("0.0");

    private boolean waitingSecond = false;
    private boolean degMode       = true;
    private boolean lastErr       = false;

    private double memory = 0.0;
    private final List<String> history;

    @FunctionalInterface
    private interface UnaryOp { double apply(double v); }

    private final Map<String, UnaryOp> U = new HashMap<>();

    public CalculationEngine(List<String> history) {
        this.history = history;

        U.put("sin",   v -> Math.sin(degMode ? Math.toRadians(v) : v));
        U.put("cos",   v -> Math.cos(degMode ? Math.toRadians(v) : v));
        U.put("tan",   v -> Math.tan(degMode ? Math.toRadians(v) : v));

        U.put("asin",  v -> {
            if (Math.abs(v) > 1) return Double.NaN;
            double r = Math.asin(v);
            return degMode ? Math.toDegrees(r) : r;
        });
        U.put("acos",  v -> {
            if (Math.abs(v) > 1) return Double.NaN;
            double r = Math.acos(v);
            return degMode ? Math.toDegrees(r) : r;
        });
        U.put("atan",  v -> {
            double r = Math.atan(v);
            return degMode ? Math.toDegrees(r) : r;
        });

        U.put("sqrt",   v -> v < 0 ? Double.NaN : Math.sqrt(v));
        U.put("log10",  v -> v <= 0 ? Double.NaN : Math.log10(v));
        U.put("ln",     v -> v <= 0 ? Double.NaN : Math.log(v));
        U.put("square", v -> v * v);
        U.put("exp",    Math::exp);
        U.put("tenPow", v -> Math.pow(10, v));

        U.put("fact", v -> {                       // factorial 0-20
            if (v < 0 || v != Math.floor(v)) return Double.NaN;
            if (v > 20) return Double.POSITIVE_INFINITY; // overflow sentinel
            double r = 1; for (int i = 2; i <= v; i++) r *= i;
            return r;
        });
    }

    public String  getDisplay()     { return waitingSecond ? expr.toString()
            : expr.toString() + input; }
    public boolean hadError()       { return lastErr; }
    public void    clearErrorFlag() { lastErr = false; }

    public void appendInput(String s) {

        if (input.toString().startsWith("Error")
                || input.toString().startsWith("Too large"))
        {
            clear();
        }
        if (waitingSecond) { input.setLength(0); waitingSecond = false; }


        if (".".equals(s)) {
            if (input.indexOf(".") >= 0)

                return;

            if ("0.0".contentEquals(input)) input.setLength(0);
            if (input.length() == 0) input.append('0');
        } else {
            if ("0.0".contentEquals(input))
                input.setLength(0);
        }


        input.append(s);
    }


    public void backspace() {
        if (waitingSecond || input.toString().startsWith("Error")) return;

        if ("0.0".contentEquals(input)) return;

        if (input.length() > 1) {
            input.deleteCharAt(input.length() - 1);
        } else {
            input.replace(0, input.length(), "0.0");
        }
    }

    public void clear() {
        expr.setLength(0);
        input.replace(0, input.length(), "0.0");
        waitingSecond = lastErr = false;
    }


    public void setBinaryOperator(String op) {


        if (waitingSecond) {
            expr.setCharAt(expr.length() - 2, op.charAt(0));
            return;
        }
        double current;
        try { current = Double.parseDouble(input.toString()); }
        catch (NumberFormatException ex) { current = 0.0; }

        expr.append(format(current)).append(" ").append(op).append(" ");
        waitingSecond = true;
    }
    public void preparePower() { setBinaryOperator("^"); }


    public void evaluate() {

        if (waitingSecond) return;

        if (expr.length() == 0) {
            input.replace(0, input.length(), format(
                    Double.parseDouble(input.toString())));
            return;
        }


        String infix = (expr.toString() + input.toString()).trim();

        List<Double> nums = new ArrayList<>();
        List<Character> ops = new ArrayList<>();
        StringBuilder buf = new StringBuilder();

        for (char c : infix.toCharArray()) {
            if ("+-×÷^%".indexOf(c) >= 0) {
                try {
                    nums.add(Double.parseDouble(buf.toString()));
                } catch (NumberFormatException ex) {
                    flagError();
                    return;
                }
                buf.setLength(0);
                ops.add(c);
            } else if (c != ' ') buf.append(c);
        }

        try {
            nums.add(Double.parseDouble(buf.toString()));
        } catch (NumberFormatException ex) {
            flagError();
            return;
        }
        applyOps(nums, ops, '^');
        applyOps(nums, ops, '×', '÷', '%');
        applyOps(nums, ops, '+', '-');

        double result = nums.get(0);
        history.add(infix + " = " + format(result));

        input.replace(0, input.length(), format(result));
        expr.setLength(0);
        waitingSecond = false;
    }


    public void applyUnary(String op) {

        double v;
        try { v = Double.parseDouble(input.toString()); }
        catch (NumberFormatException ex) { flagError(); return; }

        UnaryOp f = U.get(op);
        if (f != null) {
            double res = f.apply(v);
            if (Double.isInfinite(res)) {
                input.replace(0, input.length(), "Too large");
                expr.setLength(0);
                waitingSecond = false;
                lastErr = true;
                history.add(op + "(" + format(v) + ") = Too large");
                return;
            }

            history.add(op + "(" + format(v) + ") = " + format(res));
            input.replace(0, input.length(), format(res));
            waitingSecond = false;
            return;
        }

        double rad = degMode ? Math.toRadians(v) : v;
        double res = Double.NaN;
        history.add(op + "(" + format(v) + ") = " + format(res));
        input.replace(0, input.length(), format(res));
        waitingSecond = false;

    }



    public void toggleSign() {
        if (input.toString().startsWith("Error")) return;

        try {
            double v = Double.parseDouble(input.toString());
            if (v == 0.0) return;
            v = -v;
            input.replace(0, input.length(), format(v));
            waitingSecond = false;
        } catch (NumberFormatException ex) {
            flagError();
        }
    }


    private void flagError() {
        input.replace(0, input.length(), "Error");
        expr.setLength(0);
        waitingSecond = false;
        lastErr = true;
    }


    public void memoryStore()    { memory = Double.parseDouble(input.toString()); }
    public void memoryRecall()   { input.replace(0, input.length(), format(memory)); waitingSecond = false; }
    public void memoryClear()    { memory = 0.0; }
    public void memoryAdd()      { memory += Double.parseDouble(input.toString()); }
    public void memorySubtract() { memory -= Double.parseDouble(input.toString()); }

    public void toggleAngleMode(){ degMode = !degMode; }


    private void applyOps(List<Double> nums, List<Character> ops, char... tg) {
        for (int i = 0; i < ops.size(); ) {
            char op = ops.get(i);
            boolean match = false;
            for (char t : tg) if (op == t) { match = true; break; }
            if (!match) { i++; continue; }

            double a = nums.get(i), b = nums.get(i + 1);
            double r = switch (op) {
                case '%' -> a * b / 100;
                case '^' -> Math.pow(a, b);
                case '×' -> a * b;
                case '÷' -> b == 0 ? Double.NaN : a / b;
                case '+' -> a + b;
                case '-' -> a - b;
                default  -> Double.NaN;
            };
            nums.set(i, r); nums.remove(i + 1); ops.remove(i);
        }
    }

    private double factorial(double n) {
        if (n < 0 || n != Math.floor(n)) return Double.NaN;
        double r = 1; for (int i = 2; i <= (int)n; i++) r *= i; return r;
    }

    private static final DecimalFormat DF;
    static { var s=new DecimalFormatSymbols(Locale.US); s.setDecimalSeparator('.'); DF=new DecimalFormat("0.0########", s); }
    private String format(double d){ return Double.isFinite(d) ? DF.format(d) : "Error"; }

}
