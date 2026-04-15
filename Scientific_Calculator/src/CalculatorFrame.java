
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class CalculatorFrame extends JFrame {


    public static final Dimension BIG_BTN = new Dimension(68, 46);
    public static final int       GAP     = 12;
    public static final int       PAD     = 10;


    public static Dimension FIXED_SIZE;


    private final DisplayPanel      disp;
    private final CalculationEngine eng;
    private final JLabel            errorLabel = new JLabel(" ");
    private final List<String>      history    = new ArrayList<>();


    public CalculatorFrame() {
        super("Scientific Calculator");

        disp = new DisplayPanel();
        eng  = new CalculationEngine(history);


        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(GAP, GAP));
        getContentPane().setBackground(UiUtil.TURQ_BG);


        JLabel title = new JLabel("Scientific Calculator", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 18f));
        title.setForeground(UiUtil.TURQ);

        JPanel header = new JPanel(new BorderLayout());
        header.add(title, BorderLayout.CENTER);
        header.setBackground(Color.BLACK);
        header.setOpaque(true);
        header.setBorder(BorderFactory.createEmptyBorder(4, 0, 4, 0));
        add(header, BorderLayout.NORTH);


        add(disp, BorderLayout.PAGE_START);


        JPanel centre = new JPanel(new BorderLayout(GAP, GAP));
        centre.setBackground(UiUtil.TURQ_BG);
        centre.add(new NumericButtonPanel   (eng, disp), BorderLayout.CENTER);
        centre.add(new OperationButtonPanel (eng, disp), BorderLayout.EAST);
        centre.add(new ScientificButtonPanel(eng, disp), BorderLayout.SOUTH);
        add(centre, BorderLayout.CENTER);


        add(new MemoryPanel (eng, disp), BorderLayout.WEST);
        add(new HistoryPanel(history),   BorderLayout.EAST);


        errorLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(errorLabel, BorderLayout.SOUTH);


        new Timer(200, e -> {
            if (eng.hadError()) { errorLabel.setText("Error"); eng.clearErrorFlag(); }
            else if ("Error".equals(errorLabel.getText())) { errorLabel.setText(" "); }
        }).start();

        addKeyListener(new KeyInputHandler(eng, disp));
        setFocusable(true);


        setResizable(false);
        pack();

        if (FIXED_SIZE == null)
            FIXED_SIZE = getSize();

        setSize(FIXED_SIZE);
        setMinimumSize(FIXED_SIZE);
        setMaximumSize(FIXED_SIZE);

        setLocationRelativeTo(null);
        setVisible(true);

    }
}
