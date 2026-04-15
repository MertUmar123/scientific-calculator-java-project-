import javax.swing.*;
import java.awt.*;
import java.util.List;

public class HistoryPanel extends JPanel {

    private final DefaultListModel<String> model = new DefaultListModel<>();

    public HistoryPanel(List<String> history) {
        setBackground(UiUtil.TURQ_BG);
        setLayout(new BorderLayout());

        JList<String> list = new JList<>(model);

        list.setBackground(Color.BLACK);
        list.setOpaque(true);

        list.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                    JList<?> l, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {

                JLabel lbl = (JLabel) super.getListCellRendererComponent(
                        l, value, index, isSelected, cellHasFocus);

                lbl.setForeground(UiUtil.TURQ);


                if (isSelected) {
                    lbl.setBackground(new Color(30, 30, 30));
                    lbl.setForeground(UiUtil.TURQ);
                }
                return lbl;
            }
        });

        add(new JScrollPane(list), BorderLayout.CENTER);
        setPreferredSize(new Dimension(220, 0));


        new javax.swing.Timer(300, e -> {
            while (model.size() < history.size())
                model.addElement(history.get(model.getSize()));
        }).start();

        JScrollPane sp = new JScrollPane(list);
        UiUtil.skinScrollbar(sp.getVerticalScrollBar());
        UiUtil.skinScrollbar(sp.getHorizontalScrollBar());
        add(sp, BorderLayout.CENTER);


        JButton clear = new JButton("Clear history");
        UiUtil.style(clear);
        clear.addActionListener(e -> {
            model.clear();
            history.clear();
        });
        add(clear, BorderLayout.SOUTH);

    }
}
