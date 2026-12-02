package view;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JOptionPane;

public final class DialogUtil {

    private DialogUtil() {
    }

    private static void shrink(Container c) {
        for (Component x : c.getComponents()) {
            if (x instanceof JButton) {
                JButton b = (JButton) x;
                b.setMargin(new Insets(2, 8, 2, 8));
                b.setPreferredSize(new Dimension(70, 35));
            } else if (x instanceof Container) {
                shrink((Container) x);
            }
        }
    }

    private static int show(Component parent, Object msg, String title, int msgType, int optType) {
        JOptionPane pane = new JOptionPane(msg, msgType, optType);
        JDialog d = pane.createDialog(parent, title);
        shrink(d.getContentPane());
        d.pack();
        d.setLocationRelativeTo(parent);
        d.setVisible(true);
        d.dispose();
        Object v = pane.getValue();
        return (v instanceof Integer) ? (Integer) v : JOptionPane.CLOSED_OPTION;
    }

    public static void info(Component parent, String msg, String title) {
        show(parent, msg, title, JOptionPane.INFORMATION_MESSAGE, JOptionPane.DEFAULT_OPTION);
    }
    public static int confirm(Component parent, String msg, String title) {
        return show(parent, msg, title, JOptionPane.QUESTION_MESSAGE, JOptionPane.YES_NO_OPTION);
    }
}