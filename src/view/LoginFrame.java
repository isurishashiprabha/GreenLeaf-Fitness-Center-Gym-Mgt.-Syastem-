package view;

public class LoginFrame extends javax.swing.JFrame {

    public LoginFrame() {
        initComponents();
        arrangeLayout();
    }

    private void arrangeLayout() {
        java.awt.Container cp = getContentPane();
        cp.removeAll();
        cp.setLayout(new java.awt.BorderLayout());

        javax.swing.JPanel formSide = new javax.swing.JPanel(new java.awt.GridBagLayout());
        formSide.setBackground(java.awt.Color.WHITE);

        javax.swing.JPanel card = new javax.swing.JPanel(new java.awt.GridBagLayout());
        card.setOpaque(false);
        card.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 40, 20, 40));

        java.awt.GridBagConstraints c = new java.awt.GridBagConstraints();
        c.gridx = 0;
        c.fill = java.awt.GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;

        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblTitle.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        lblTitle.setForeground(new java.awt.Color(34, 197, 94));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel1.setText("Welcome Back");
        jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 28));
        jLabel1.setForeground(new java.awt.Color(16, 32, 24));
        lblUsername.setForeground(new java.awt.Color(55, 65, 81));
        lblPassword.setForeground(new java.awt.Color(55, 65, 81));

        c.gridy = 0;
        c.insets = new java.awt.Insets(0, 0, 6, 0);
        card.add(lblTitle, c);
        c.gridy = 1;
        c.insets = new java.awt.Insets(0, 0, 24, 0);
        card.add(jLabel1, c);
        c.gridy = 2;
        c.insets = new java.awt.Insets(0, 0, 4, 0);
        card.add(lblUsername, c);
        c.gridy = 3;
        c.insets = new java.awt.Insets(0, 0, 14, 0);
        txtUsername.setPreferredSize(new java.awt.Dimension(260, 36));
        card.add(txtUsername, c);
        c.gridy = 4;
        c.insets = new java.awt.Insets(0, 0, 4, 0);
        card.add(lblPassword, c);
        c.gridy = 5;
        c.insets = new java.awt.Insets(0, 0, 24, 0);
        txtPassword.setPreferredSize(new java.awt.Dimension(260, 36));
        card.add(txtPassword, c);
        c.gridy = 6;
        c.insets = new java.awt.Insets(0, 0, 0, 0);
        btnLogin.setPreferredSize(new java.awt.Dimension(280, 42));
        btnLogin.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
        btnLogin.setBackground(new java.awt.Color(34, 197, 94));
        btnLogin.setForeground(java.awt.Color.WHITE);
        btnLogin.putClientProperty("FlatLaf.style",
                "background: #22c55e; foreground: #ffffff; borderColor: #22c55e; "
                + "hoverBackground: #16a34a; hoverBorderColor: #16a34a; hoverForeground: #ffffff; "
                + "pressedBackground: #15803d; focusWidth: 0; arc: 16");
        card.add(btnLogin, c);

        formSide.add(card, new java.awt.GridBagConstraints());

        GymBanner banner = new GymBanner();
        banner.setPreferredSize(new java.awt.Dimension(430, 540));

        javax.swing.JPanel strip = new javax.swing.JPanel();
        strip.setBackground(new java.awt.Color(34, 197, 94));
        strip.setPreferredSize(new java.awt.Dimension(100, 6));

        cp.add(banner, java.awt.BorderLayout.WEST);
        cp.add(formSide, java.awt.BorderLayout.CENTER);
        cp.add(strip, java.awt.BorderLayout.SOUTH);

        txtUsername.addActionListener(e -> txtPassword.requestFocus());
        txtPassword.addActionListener(e -> btnLoginActionPerformed(e));
        setTitle("GreenLeaf Fitness Center - Login");
        setMinimumSize(new java.awt.Dimension(860, 540));
        setSize(880, 560);
        setLocationRelativeTo(null);
    }

    private static class GymBanner extends javax.swing.JPanel {

        @Override
        protected void paintComponent(java.awt.Graphics g) {
            super.paintComponent(g);
            java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();
            g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING,
                    java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(java.awt.RenderingHints.KEY_TEXT_ANTIALIASING,
                    java.awt.RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();

            g2.setPaint(new java.awt.GradientPaint(0, 0, new java.awt.Color(8, 24, 16),
                    w, h, new java.awt.Color(22, 101, 52)));
            g2.fillRect(0, 0, w, h);

            g2.setColor(new java.awt.Color(255, 255, 255, 10));
            g2.setStroke(new java.awt.BasicStroke(18f));
            for (int x = -h; x < w; x += 70) {
                g2.drawLine(x, h, x + h, 0);
            }

            double s = Math.min(w, h) / 520.0;
            int cx = w / 2;
            int cy = (int) (h * 0.36);
            java.awt.Graphics2D d = (java.awt.Graphics2D) g2.create();
            d.rotate(Math.toRadians(-14), cx, cy);

            int hw = (int) (112 * s);
            int barHalf = (int) (hw + 92 * s);

            d.setColor(new java.awt.Color(209, 213, 219));
            d.fillRoundRect(cx - barHalf, cy - (int) (7 * s), barHalf * 2, (int) (14 * s),
                    (int) (14 * s), (int) (14 * s));

            d.setColor(new java.awt.Color(75, 85, 99));
            d.fillRect(cx - (int) (55 * s), cy - (int) (8 * s), (int) (110 * s), (int) (16 * s));
            d.setColor(new java.awt.Color(107, 114, 128));
            for (int i = -50; i <= 50; i += 10) {
                d.drawLine(cx + (int) (i * s), cy - (int) (8 * s), cx + (int) (i * s), cy + (int) (8 * s));
            }

            int[] off = {0, 30, 58, 82};
            int[] pw = {26, 22, 18, 12};
            int[] ph = {170, 134, 98, 52};
            java.awt.Color[] col = {
                new java.awt.Color(34, 197, 94),
                new java.awt.Color(22, 163, 74),
                new java.awt.Color(21, 128, 61),
                new java.awt.Color(209, 213, 219)
            };
            for (int side = -1; side <= 1; side += 2) {
                for (int i = 0; i < off.length; i++) {
                    int pwS = (int) (pw[i] * s);
                    int phS = (int) (ph[i] * s);
                    int px = cx + side * (int) ((112 + off[i]) * s) - pwS / 2;
                    d.setColor(col[i]);
                    d.fillRoundRect(px, cy - phS / 2, pwS, phS, (int) (10 * s), (int) (10 * s));
                    d.setColor(new java.awt.Color(255, 255, 255, 55));
                    d.fillRoundRect(px + (int) (3 * s), cy - phS / 2 + (int) (6 * s),
                            Math.max(2, (int) (4 * s)), phS - (int) (12 * s), 4, 4);
                }
            }
            d.dispose();

            int ty = (int) (h * 0.62);
            g2.setColor(java.awt.Color.WHITE);
            g2.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 40));
            drawCentered(g2, "GREENLEAF", w, ty);

            g2.setColor(new java.awt.Color(74, 222, 128));
            g2.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 16));
            drawCentered(g2, "F I T N E S S   C E N T E R", w, ty + 30);

            g2.setColor(new java.awt.Color(209, 250, 229));
            g2.setFont(new java.awt.Font("Segoe UI", java.awt.Font.ITALIC, 15));
            drawCentered(g2, "Train hard. Stay strong. Stay green.", w, ty + 78);

            g2.setColor(new java.awt.Color(255, 255, 255, 110));
            g2.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
            drawCentered(g2, "MEMBERS  \u2022  TRAINERS  \u2022  SESSIONS  \u2022  EQUIPMENT", w, h - 36);

            g2.dispose();
        }

        private void drawCentered(java.awt.Graphics2D g2, String text, int width, int y) {
            int tw = g2.getFontMetrics().stringWidth(text);
            g2.drawString(text, (width - tw) / 2, y);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        lblUsername = new javax.swing.JLabel();
        lblPassword = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        btnLogin = new javax.swing.JButton();
        lblTitle = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("Login");

        lblUsername.setText("Username :");

        lblPassword.setText("Password : ");

        btnLogin.setText("Login");
        btnLogin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoginActionPerformed(evt);
            }
        });

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblTitle.setText("GREENLEAF FITNESS CENTER");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(btnLogin)
                .addGap(154, 154, 154))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(174, 174, 174))
            .addGroup(layout.createSequentialGroup()
                .addGap(115, 115, 115)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitle)
                    .addComponent(lblUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblPassword)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(txtPassword, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                        .addComponent(txtUsername, javax.swing.GroupLayout.Alignment.LEADING)))
                .addContainerGap(86, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(lblTitle)
                .addGap(18, 18, 18)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblUsername)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblPassword)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addComponent(btnLogin)
                .addContainerGap(33, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoginActionPerformed
        // TODO add your handling code here:
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());

        try {

            service.AuthenticationService auth
                    = new service.AuthenticationService();

            String receptionistName
                    = auth.login(username, password);

            if (receptionistName != null) {

                DialogUtil.info(this, "Login Successful!", "Login");
                System.out.println("Opening Dashboard...");
                System.out.println("Dashboard Created!");
                DashboardFrame dashboard = new DashboardFrame(receptionistName, username);
                dashboard.setLocationRelativeTo(null);
                dashboard.setVisible(true);
                System.out.println("Dashboard Visible!");

                this.dispose();

            } else {

                javax.swing.JOptionPane.showMessageDialog(
                        this,
                        "Invalid Username or Password!",
                        "Login Failed",
                        javax.swing.JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (java.sql.SQLException e) {

            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Database Error: " + e.getMessage()
            );
        } catch (Exception e) {
            e.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Dashboard Error: " + e.getMessage()
            );
        }
    }//GEN-LAST:event_btnLoginActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {

        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(LoginFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(LoginFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(LoginFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(LoginFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new LoginFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLogin;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}
