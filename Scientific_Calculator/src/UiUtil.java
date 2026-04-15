

import javax.swing.*;
import javax.swing.plaf.basic.BasicScrollBarUI;
import javax.swing.text.JTextComponent;
import java.awt.*;


public final class UiUtil {


    public static final Color TURQ     = new Color(0, 180, 200);
    public static final Color TURQ_BG  = new Color(0,  40,  50);
    private  static final Color BLACK  = Color.BLACK;
    private  static final Font  BTN_FONT = new Font("SansSerif", Font.BOLD, 14);

    private UiUtil() { }




    public static void style(JButton b) {
        b.setBackground(BLACK);
        b.setForeground(TURQ);
        b.setFocusPainted(false);
        b.setFont(BTN_FONT);
    }


    public static void styleLabel(JLabel lbl)    { lbl.setForeground(TURQ); }

    public static void styleText(JTextComponent tc) {
        tc.setForeground(TURQ);
        tc.setCaretColor(TURQ);
    }


    public static void skinScrollbar(JScrollBar sb) {

        sb.setUI(new BasicScrollBarUI() {


            @Override protected void configureScrollBarColors() {
                trackColor               = BLACK;   // track
                thumbColor               = TURQ;    // thumb
                thumbDarkShadowColor     = TURQ;
                thumbHighlightColor      = TURQ;
                thumbLightShadowColor    = TURQ;
            }


            @Override protected JButton createDecreaseButton(int orientation) {
                return invisibleButton();
            }
            @Override protected JButton createIncreaseButton(int orientation) {
                return invisibleButton();
            }

            private JButton invisibleButton() {
                JButton b = new JButton();
                b.setPreferredSize(new Dimension(0, 0));
                b.setOpaque(false);
                b.setFocusable(false);
                b.setBorderPainted(false);
                b.setContentAreaFilled(false);
                return b;
            }
        });

        sb.setUnitIncrement(12);
    }
}
