
import javax.swing.*;
import java.awt.*;

public class MemoryPanel extends JPanel {

    public MemoryPanel(CalculationEngine eng, DisplayPanel disp) {
        setBackground(UiUtil.TURQ_BG);

        setLayout(new GridLayout(
                5, 1,
                CalculatorFrame.GAP,
                CalculatorFrame.GAP));

        setBorder(BorderFactory.createEmptyBorder(
                CalculatorFrame.PAD, CalculatorFrame.PAD,
                CalculatorFrame.PAD, CalculatorFrame.PAD));

        Object[][] memKeys = {
                {"MS", "store"},
                {"MR", "recall"},
                {"MC", "clear"},
                {"M+", "add"},
                {"M−", "sub"}
        };

        for (Object[] it : memKeys) {

            JButton btn = new JButton((String) it[0]);
            UiUtil.style(btn);

            btn.setFocusable(false);

            btn.addActionListener(e -> {
                switch ((String) it[1]) {
                    case "store"  -> eng.memoryStore();
                    case "recall" -> eng.memoryRecall();
                    case "clear"  -> eng.memoryClear();
                    case "add"    -> eng.memoryAdd();
                    case "sub"    -> eng.memorySubtract();
                }
                disp.setValue(eng.getDisplay());
            });

            add(btn);
        }
    }
}
