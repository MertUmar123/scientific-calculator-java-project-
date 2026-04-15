import javax.swing.*;
import java.awt.*;
import java.util.*;

public class ScientificButtonPanel extends JPanel {


    private static final Dimension BTN_SIZE = new Dimension(80, 36);
    private static final Font      BTN_FONT = new Font("SansSerif", Font.BOLD, 14);

    public ScientificButtonPanel(CalculationEngine eng, DisplayPanel disp) {
        setBackground(UiUtil.TURQ_BG);

        setLayout(new GridLayout(
                4, 4,
                CalculatorFrame.GAP, CalculatorFrame.GAP));
        setBorder(BorderFactory.createEmptyBorder(
                CalculatorFrame.PAD, CalculatorFrame.PAD,
                CalculatorFrame.PAD, CalculatorFrame.PAD));


        Map<String, Runnable> m = new LinkedHashMap<>();
        m.put("sin",  () -> eng.applyUnary("sin"));
        m.put("cos",  () -> eng.applyUnary("cos"));
        m.put("tan",  () -> eng.applyUnary("tan"));
        m.put("√",    () -> eng.applyUnary("sqrt"));
        m.put("log",  () -> eng.applyUnary("log10"));
        m.put("ln",   () -> eng.applyUnary("ln"));
        m.put("x^y",  eng::preparePower);
        m.put("x²",   () -> eng.applyUnary("square"));
        m.put("eˣ",   () -> eng.applyUnary("exp"));
        m.put("10ˣ",  () -> eng.applyUnary("tenPow"));
        m.put("n!",   () -> eng.applyUnary("fact"));
        m.put("asin", () -> eng.applyUnary("asin"));
        m.put("acos", () -> eng.applyUnary("acos"));
        m.put("atan", () -> eng.applyUnary("atan"));


        add(new JLabel());


        JButton mode = new JButton("deg");
        UiUtil.style(mode);
        mode.setFocusable(false);

        mode.addActionListener(e -> {
            eng.toggleAngleMode();
            boolean deg = mode.getText().equals("deg");
            mode.setText(deg ? "rad" : "deg");

            if (deg) {
                mode.setBackground(Color.BLACK);
                mode.setForeground(new Color(0x00C8FF));
            } else {
                mode.setBackground(Color.DARK_GRAY);
                mode.setForeground(new Color(0x00C8FF));
            }

            disp.setValue(eng.getDisplay());
        });
        add(mode);


        m.forEach((txt, run) -> {
            JButton b = new JButton(txt);
            UiUtil.style(b);
            b.setFocusable(false);
            b.setPreferredSize(BTN_SIZE);
            b.setFont(BTN_FONT);
            b.addActionListener(e -> { run.run(); disp.setValue(eng.getDisplay()); });
            add(b);
        });
    }
}
