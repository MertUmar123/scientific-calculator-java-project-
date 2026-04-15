
import javax.swing.*;
import java.awt.*;

public class NumericButtonPanel extends JPanel {

    public NumericButtonPanel(CalculationEngine eng, DisplayPanel disp) {
        setBackground(UiUtil.TURQ_BG);

        setLayout(new GridLayout(4, 3,
                CalculatorFrame.GAP, CalculatorFrame.GAP));

        String[] keys = {
                "7","8","9",
                "4","5","6",
                "1","2","3",
                "+/-","0","."
        };

        for (String key : keys) {

            JButton btn = new JButton(key);
            UiUtil.style(btn);

            btn.setPreferredSize(CalculatorFrame.BIG_BTN);
            btn.setFont(btn.getFont().deriveFont(16f));
            btn.setMargin(new Insets(4,4,4,4));

            btn.setFocusable(false);

            btn.addActionListener(e -> {
                if ("+/-".equals(key)) {
                    eng.toggleSign();
                } else {
                    eng.appendInput(key);
                }
                disp.setValue(eng.getDisplay());
            });

            add(btn);
        }
    }
}
