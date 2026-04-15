
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainMenu extends JFrame {

    private static final String BG_PATH = "/bg.png";

    public MainMenu() {
        super("Scientific Calculator");
        setDefaultCloseOperation(EXIT_ON_CLOSE);


        Dimension size = (CalculatorFrame.FIXED_SIZE != null)
                ? CalculatorFrame.FIXED_SIZE
                : new Dimension(820, 560);
        setSize(size);
        setResizable(false);
        setLocationRelativeTo(null);

        Image bgImg = new ImageIcon(getClass().getResource(BG_PATH)).getImage();

        JPanel bg = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                int pw = getWidth(),  ph = getHeight();
                int iw = bgImg.getWidth(this), ih = bgImg.getHeight(this);
                if (iw <= 0 || ih <= 0) return;

                double rp = (double) pw / ph, ri = (double) iw / ih;
                int w, h;
                if (rp > ri) { w = pw; h = (int) (pw / ri); }
                else         { h = ph; w = (int) (ph * ri); }
                int x = (pw - w) / 2, y = (ph - h) / 2;
                g.drawImage(bgImg, x, y, w, h, this);
            }
        };
        bg.setOpaque(false);
        setContentPane(bg);

        JButton startBtn = new JButton("Start");
        JButton exitBtn  = new JButton("Exit");
        UiUtil.style(startBtn);
        UiUtil.style(exitBtn);

        Dimension MENU_BTN = new Dimension(160, 48);
        Font bigF = startBtn.getFont().deriveFont(Font.BOLD, 16f);
        for (JButton b : List.of(startBtn, exitBtn)) {
            b.setPreferredSize(MENU_BTN);
            b.setMaximumSize(MENU_BTN);
            b.setFont(bigF);
        }

        Box box = Box.createVerticalBox();
        box.add(startBtn);
        box.add(Box.createVerticalStrut(20));   // gap
        box.add(exitBtn);
        box.setOpaque(false);

        JPanel centre = new JPanel(new GridBagLayout());
        centre.setOpaque(false);
        centre.add(box, new GridBagConstraints());

        bg.add(centre, BorderLayout.CENTER);


        startBtn.addActionListener(e -> { new CalculatorFrame(); dispose(); });
        exitBtn .addActionListener(e -> System.exit(0));


        setVisible(true);
    }
}
