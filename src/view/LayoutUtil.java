package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;

public final class LayoutUtil {

    private static final Color BORDER = new Color(226, 232, 240);

    private LayoutUtil() {
    }

    /**
     * Arranges a typical CRUD screen:
     * title, a card with the input fields (label above field, 'cols' columns),
     * a row of buttons and a table that fills the rest of the panel.
     *
     * @param root    the panel created by the designer (e.g. MemberPanel)
     * @param title   heading shown on top
     * @param cols    number of field columns
     * @param pairs   {label, input, label, input, ...} in the order to show
     * @param buttons buttons in the order to show
     * @param scroll  the scroll pane that holds the table
     */
    public static void crudScreen(JPanel root, String title, int cols,
            JComponent[] pairs, JButton[] buttons, JScrollPane scroll) {

        root.removeAll();
        root.setLayout(new BorderLayout(0, 16));
        root.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));

        JLabel heading = new JLabel(title);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setForeground(new Color(22, 101, 52));

        RoundedPanel card = new RoundedPanel();
        card.setBackground(Color.WHITE);
        card.setLayout(new BorderLayout(0, 8));
        card.setBorder(BorderFactory.createEmptyBorder(18, 18, 14, 18));

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);

        for (int i = 0; i < pairs.length / 2; i++) {
            JComponent label = pairs[i * 2];
            JComponent input = pairs[i * 2 + 1];
            int col = i % cols;
            int row = i / cols;

            GridBagConstraints lc = new GridBagConstraints();
            lc.gridx = col;
            lc.gridy = row * 2;
            lc.anchor = GridBagConstraints.WEST;
            lc.insets = new Insets(0, 8, 3, 8);
            form.add(label, lc);

            input.setPreferredSize(new Dimension(150, 34));
            input.setMinimumSize(new Dimension(90, 34));
            GridBagConstraints ic = new GridBagConstraints();
            ic.gridx = col;
            ic.gridy = row * 2 + 1;
            ic.weightx = 1.0;
            ic.fill = GridBagConstraints.HORIZONTAL;
            ic.insets = new Insets(0, 8, 12, 8);
            form.add(input, ic);
        }

        JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        buttonRow.setOpaque(false);
        buttonRow.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        for (JButton b : buttons) {
            b.setPreferredSize(new Dimension(110, 36));
            buttonRow.add(b);
        }

        card.add(form, BorderLayout.CENTER);
        card.add(buttonRow, BorderLayout.SOUTH);

        JPanel north = new JPanel(new BorderLayout(0, 12));
        north.setOpaque(false);
        north.add(heading, BorderLayout.NORTH);
        north.add(card, BorderLayout.CENTER);
        
        tidyTable(scroll);

        root.add(north, BorderLayout.NORTH);
        root.add(scroll, BorderLayout.CENTER);
        root.revalidate();
        root.repaint();
    }

    public static void tidyTable(JScrollPane scroll) {
        scroll.setBorder(BorderFactory.createLineBorder(BORDER));
        scroll.getViewport().setBackground(Color.WHITE);
        scroll.setPreferredSize(new Dimension(300, 200));
        Component view = scroll.getViewport().getView();
        if (view instanceof JTable) {
            JTable t = (JTable) view;
            t.setFillsViewportHeight(true);
            t.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
            t.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            t.setRowHeight(32);
            t.getTableHeader().setReorderingAllowed(false);
            t.getTableHeader().setPreferredSize(new Dimension(100, 38));
        }
    }

    public static JPanel vertical() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setOpaque(false);
        return p;
    }
}
