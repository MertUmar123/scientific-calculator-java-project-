import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class KeyInputHandler extends KeyAdapter {

    private final CalculationEngine eng;
    private final DisplayPanel      disp;

    public KeyInputHandler(CalculationEngine eng, DisplayPanel disp) {
        this.eng  = eng;
        this.disp = disp;
    }

    private void refresh() { disp.setValue(eng.getDisplay()); }

    @Override public void keyPressed(KeyEvent e) {

        switch (e.getKeyCode()) {

            case KeyEvent.VK_BACK_SPACE -> {
                eng.backspace();
                refresh();
            }

            case KeyEvent.VK_ENTER -> {
                eng.evaluate();
                refresh();
            }
        }
    }

    @Override public void keyTyped(KeyEvent e) {
        char ch = e.getKeyChar();


        String dispText = eng.getDisplay();
        if (eng.hadError() ||
                dispText.startsWith("Error") ||
                dispText.startsWith("Too large"))
        {
            eng.clear();
        }


        if (Character.isDigit(ch) || ch == '.') {
            eng.appendInput(String.valueOf(ch));
            refresh();
            return;
        }

        switch (ch) {
            case '%'              -> eng.setBinaryOperator("%");
            case '+'              -> eng.setBinaryOperator("+");
            case '-'              -> eng.setBinaryOperator("-");
            case '*', '×'         -> eng.setBinaryOperator("×");
            case '/', '÷', '?'    -> eng.setBinaryOperator("÷");
            case '^'              -> eng.preparePower();
            case '='              -> eng.evaluate();
            case '_'              -> eng.setBinaryOperator("-");
            case 'c', 'C'         -> eng.clear();
            default               -> { return; }
        }
        refresh();
    }
}
