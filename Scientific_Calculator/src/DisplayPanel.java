import javax.swing.*;
import java.awt.*;

public class DisplayPanel extends JPanel {


    private final JTextField field;

    public DisplayPanel() {
        setBackground(UiUtil.TURQ_BG);
        setLayout(new BorderLayout());

        setBackground(Color.BLACK);

        field = new JTextField("0.0");
        field.setHorizontalAlignment(SwingConstants.RIGHT);
        field.setEditable(false);
        field.setFont(new Font("Consolas", Font.BOLD, 24));
        field.setForeground(UiUtil.TURQ);
        field.setBackground(Color.BLACK);
        field.setCaretColor(UiUtil.TURQ);
        field.setBorder(BorderFactory.createEmptyBorder(4, 6, 4, 6));

        add(field, BorderLayout.CENTER);
    }

    public void setValue(String v) { field.setText(v); }
}
