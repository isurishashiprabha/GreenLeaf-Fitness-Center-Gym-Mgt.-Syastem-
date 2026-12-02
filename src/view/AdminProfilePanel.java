package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import service.AuthenticationService;

/**
 * Profile page that is shown only when the admin is logged in.
 * The admin can edit the display name and change the password.
 * The username is read-only so the admin account is never lost.
 */
public class AdminProfilePanel extends JPanel {

    private static final Color HEADING = new Color(22, 101, 52);
    private static final Color LABEL = new Color(55, 65, 81);
    private static final Color TEXT = new Color(31, 41, 55);

    private final AuthenticationService auth = new AuthenticationService();
    private final String username;
    private String currentName;

    private final JTextField txtUsername = new JTextField();
    private final JTextField txtName = new JTextField();
    private final JPasswordField txtCurrentPassword = new JPasswordField();
    private final JPasswordField txtNewPassword = new JPasswordField();
    private final JPasswordField txtConfirmPassword = new JPasswordField();
    private final JLabel lblAvatar = new JLabel("", JLabel.CENTER);
    private final JLabel lblShownName = new JLabel();

    public AdminProfilePanel(String username, String displayName) {
        this.username = username;
        this.currentName = displayName;
        loadProfile();
        buildLayout();
        fillFields();
    }

    private void loadProfile() {
        try {
            String fromDb = auth.getProfileName(username);
            if (fromDb != null && !fromDb.trim().isEmpty()) {
                currentName = fromDb;
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Could not load profile: " + ex.getMessage(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void fillFields() {
        txtUsername.setText(username);
        txtName.setText(currentName == null ? "" : currentName);
        txtCurrentPassword.setText("");
        txtNewPassword.setText("");
        txtConfirmPassword.setText("");
        refreshHeader();
    }

    private void refreshHeader() {
        String n = currentName == null ? "" : currentName.trim();
        lblShownName.setText(n.isEmpty() ? username : n);
        lblAvatar.setText(n.isEmpty()
                ? username.substring(0, 1).toUpperCase()
                : n.substring(0, 1).toUpperCase());
    }

    private JLabel label(String text) {
        JLabel l = new JLabel(text);
        l.setForeground(LABEL);
        return l;
    }

    private void buildLayout() {
        setLayout(new BorderLayout(0, 16));
        setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));

        JLabel heading = new JLabel("Admin Profile");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setForeground(HEADING);

        // ---- avatar + name header ----
        lblAvatar.setPreferredSize(new Dimension(64, 64));
        lblAvatar.setOpaque(true);
        lblAvatar.setBackground(new Color(21, 128, 61));
        lblAvatar.setForeground(Color.WHITE);
        lblAvatar.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblAvatar.putClientProperty("FlatLaf.style", "arc: 999");

        lblShownName.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblShownName.setForeground(TEXT);
        JLabel lblRole = new JLabel("Administrator");
        lblRole.setForeground(HEADING);
        lblRole.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JPanel nameBox = new JPanel();
        nameBox.setOpaque(false);
        nameBox.setLayout(new javax.swing.BoxLayout(nameBox, javax.swing.BoxLayout.Y_AXIS));
        nameBox.add(lblShownName);
        nameBox.add(lblRole);

        JPanel header = new JPanel(new BorderLayout(14, 0));
        header.setOpaque(false);
        header.add(lblAvatar, BorderLayout.WEST);
        header.add(nameBox, BorderLayout.CENTER);

        // ---- form ----
        txtUsername.setEditable(false);
        txtUsername.setBackground(new Color(243, 244, 246));
        txtUsername.setForeground(TEXT);

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);

        addRow(form, 0, label("Username (cannot be changed)"), txtUsername);
        addRow(form, 2, label("Full Name"), txtName);

        JLabel pwHeading = new JLabel("Change Password (leave blank to keep the current one)");
        pwHeading.setFont(new Font("Segoe UI", Font.BOLD, 14));
        pwHeading.setForeground(HEADING);
        GridBagConstraints pc = new GridBagConstraints();
        pc.gridx = 0;
        pc.gridy = 4;
        pc.anchor = GridBagConstraints.WEST;
        pc.insets = new Insets(8, 8, 8, 8);
        form.add(pwHeading, pc);

        addRow(form, 5, label("Current Password"), txtCurrentPassword);
        addRow(form, 7, label("New Password"), txtNewPassword);
        addRow(form, 9, label("Confirm New Password"), txtConfirmPassword);

        JButton btnSave = new JButton("Save Changes");
        btnSave.setPreferredSize(new Dimension(150, 38));
        btnSave.putClientProperty("FlatLaf.style",
                "background: #15803d; foreground: #ffffff; borderColor: #15803d; "
                + "hoverBackground: #166534; hoverForeground: #ffffff; "
                + "pressedBackground: #14532d; focusWidth: 0; arc: 16");
        btnSave.setBackground(new Color(21, 128, 61));
        btnSave.setForeground(Color.WHITE);
        btnSave.addActionListener(e -> save());

        JButton btnReset = new JButton("Reset");
        btnReset.setPreferredSize(new Dimension(110, 38));
        btnReset.addActionListener(e -> fillFields());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        buttons.setOpaque(false);
        buttons.add(btnSave);
        buttons.add(btnReset);

        RoundedPanel card = new RoundedPanel();
        card.setBackground(Color.WHITE);
        card.setLayout(new BorderLayout(0, 12));
        card.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        card.add(header, BorderLayout.NORTH);
        card.add(form, BorderLayout.CENTER);
        card.add(buttons, BorderLayout.SOUTH);

        JPanel center = new JPanel(new BorderLayout());
        center.setOpaque(false);
        card.setPreferredSize(new Dimension(520, 560));
        JPanel wrap = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        wrap.setOpaque(false);
        wrap.add(card);
        center.add(wrap, BorderLayout.NORTH);

        add(heading, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);
    }

    private void addRow(JPanel form, int row, JLabel label, javax.swing.JComponent input) {
        GridBagConstraints lc = new GridBagConstraints();
        lc.gridx = 0;
        lc.gridy = row;
        lc.anchor = GridBagConstraints.WEST;
        lc.insets = new Insets(0, 8, 3, 8);
        form.add(label, lc);

        input.setPreferredSize(new Dimension(320, 34));
        GridBagConstraints ic = new GridBagConstraints();
        ic.gridx = 0;
        ic.gridy = row + 1;
        ic.weightx = 1.0;
        ic.fill = GridBagConstraints.HORIZONTAL;
        ic.insets = new Insets(0, 8, 10, 8);
        form.add(input, ic);
    }

    private void save() {
        String newName = txtName.getText().trim();
        String current = new String(txtCurrentPassword.getPassword());
        String newPw = new String(txtNewPassword.getPassword());
        String confirm = new String(txtConfirmPassword.getPassword());
        boolean changingPassword = !current.isEmpty() || !newPw.isEmpty() || !confirm.isEmpty();

        try {
            util.ValidationUtil.requireText(newName, "Name");

            if (changingPassword && !newPw.equals(confirm)) {
                throw new IllegalArgumentException(
                        "New password and confirmation do not match.");
            }

            if (changingPassword) {
                auth.changePassword(username, current, newPw);
            }

            auth.updateProfileName(username, newName);
            currentName = newName;
            fillFields();

            DialogUtil.info(this,
                    changingPassword
                            ? "Profile and password updated successfully."
                            : "Profile updated successfully.",
                    "Admin Profile");

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Invalid Input", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Database Error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
