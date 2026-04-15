
import javax.swing.*;
import java.awt.*;

public class OperationButtonPanel extends JPanel {

    public OperationButtonPanel(CalculationEngine eng, DisplayPanel disp) {
        setBackground(UiUtil.TURQ_BG);

        setLayout(new GridLayout(4, 2,
                CalculatorFrame.GAP, CalculatorFrame.GAP));

        String[] ops = { "+", "-", "×", "÷", "%", "=", "C" };

        for (String op : ops) {

            JButton btn = new JButton(op);
            UiUtil.style(btn);

            btn.setPreferredSize(CalculatorFrame.BIG_BTN);
            btn.setFont(btn.getFont().deriveFont(16f));
            btn.setMargin(new Insets(4,4,4,4));

            btn.setFocusable(false);

            btn.addActionListener(e -> {
                switch (op) {
                    case "C" -> eng.clear();
                    case "=" -> eng.evaluate();
                    default  -> eng.setBinaryOperator(op);
                }
                disp.setValue(eng.getDisplay());
            });

            add(btn);
        }

        add(new JLabel());
    }
}
