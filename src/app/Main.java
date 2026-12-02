package app;

import com.formdev.flatlaf.FlatIntelliJLaf;
import config.DBConnection;
import java.sql.Connection;
import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) {
        FlatIntelliJLaf.setup();
        UIManager.put("Button.arc", 15);
        UIManager.put("Component.arc", 12);
        UIManager.put("TextComponent.arc", 10);
        UIManager.put("Table.rowHeight", 30);

        UIManager.put("Button.background", new java.awt.Color(200, 252, 231));
        UIManager.put("Button.foreground", java.awt.Color.BLACK);
        UIManager.put("Button.hoverBackground", new java.awt.Color(134, 239, 172));
        UIManager.put("Button.focusedBorderColor", new java.awt.Color(34, 197, 94));

        UIManager.put("TextField.arc", 12);
        UIManager.put("TextField.background", java.awt.Color.WHITE);
        UIManager.put("TextField.focuseBorderColor", new java.awt.Color(34, 197, 94));

        UIManager.put("ComboBox.arc", 12);
        UIManager.put("ComboBox.background", java.awt.Color.WHITE);
        UIManager.put("ComboBox.focusedBorderColor", new java.awt.Color(34, 197, 94));

        UIManager.put("Table.rowHeight", 32);
        UIManager.put("Table.showHorizontalLines", true);
        UIManager.put("Table.showVerticalLines", false);
        UIManager.put("Table.selectionBackground", new java.awt.Color(220, 252, 231));
        UIManager.put("Table.selectionForeground", new java.awt.Color(22, 101, 52));

        UIManager.put("TableHeader.background", new java.awt.Color(187, 247, 208));
        UIManager.put("TableHeader.foreground", java.awt.Color.BLACK);
        UIManager.put("TableHeader.height", 38);

        UIManager.put("Button.arc", 15);
        UIManager.put("Button.margin",
                new java.awt.Insets(10, 15, 10, 15));
        UIManager.put("Button.hoverBackground",
                new java.awt.Color(220, 252, 231));
        UIManager.put("Button.hoverForeground",
                new java.awt.Color(20, 83, 45));

        UIManager.put("Button.background", new java.awt.Color(187, 247, 208));
        UIManager.put("Button.foreground", java.awt.Color.BLACK);
        UIManager.put("Button.hoverBackground", new java.awt.Color(134, 239, 172));
        UIManager.put("Button.arc", 15);

        UIManager.put("Panel.background", new java.awt.Color(248, 250, 252));

        UIManager.put("Component.borderColor",
                new java.awt.Color(226, 232, 240));

        UIManager.put("Table.background", java.awt.Color.WHITE);
        UIManager.put("Table.alternateRowColor",
                new java.awt.Color(240, 253, 244));

        UIManager.put("Label.font",
                new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));

        UIManager.put("TitlePane.background",
                new java.awt.Color(22, 101, 52));

        UIManager.put("TitlePane.foreground",
                java.awt.Color.WHITE);

        UIManager.put("TitlePane.unifiedBackground", false);

        UIManager.put("ScrollBar.width", 12);
        UIManager.put("ScrollBar.thumb",
                new java.awt.Color(34, 197, 94));

        UIManager.put("defaultFont",
                new java.awt.Font("Segoe UI",
                        java.awt.Font.PLAIN, 14));

        UIManager.put("OptionPane.background",
                new java.awt.Color(248, 250, 252));

        UIManager.put("OptionPane.messageForeground",
                new java.awt.Color(31, 41, 55));

        UIManager.put("OptionPane.messageFont",
                new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));

        UIManager.put("Component.arc", 12);
        UIManager.put("TextField.arc", 12);
        UIManager.put("PasswordField.arc", 12);
        UIManager.put("ComboBox.arc", 12);
        UIManager.put("Button.arc", 15);
        UIManager.put("ProgressBar.arc", 10);

        UIManager.put("Component.focusColor",
                new java.awt.Color(34, 197, 94));

        UIManager.put("Component.focusedBorderColor",
                new java.awt.Color(34, 197, 94));

        UIManager.put("TextField.selectionBackground",
                new java.awt.Color(187, 247, 208));

        UIManager.put("TextField.selectionForeground",
                new java.awt.Color(20, 83, 45));

        UIManager.put("Button.default.background", new java.awt.Color(229, 231, 235));       
        UIManager.put("Button.default.foreground", new java.awt.Color(31, 41, 55));          
        UIManager.put("Button.default.borderColor", new java.awt.Color(209, 213, 219));
        UIManager.put("Button.default.hoverBackground", new java.awt.Color(209, 213, 219));   
        UIManager.put("Button.default.pressedBackground", new java.awt.Color(156, 163, 175));
        UIManager.put("Button.default.focusedBorderColor", new java.awt.Color(34, 197, 94));  
        UIManager.put("Button.default.focusColor", new java.awt.Color(34, 197, 94));
        UIManager.put("Button.default.boldText", false);

        try (Connection con = DBConnection.getConnection()) {

            System.out.println("Database Connected Successfully!");

            javax.swing.SwingUtilities.invokeLater(() -> {
                new view.LoginFrame().setVisible(true);
            });

        } catch (Exception e) {

            System.out.println("Database Connection Failed!");
            e.printStackTrace();

            javax.swing.JOptionPane.showMessageDialog(
                    null,
                    "Database Connection Failed!\n" + e.getMessage()
            );
        }
    }
}
