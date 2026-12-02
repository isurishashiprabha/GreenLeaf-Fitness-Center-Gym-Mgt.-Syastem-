package view;

import view.DashboardPanel;
import view.MemberPanel;
import view.TrainerPanel;
import view.SessionPanel;
import view.PaymentPanel;
import view.EquipmentPanel;
import view.SearchPanel;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class DashboardFrame extends javax.swing.JFrame {

    private javax.swing.JLabel lblTime;
    private javax.swing.JLabel lblDay;
    private javax.swing.JLabel lblDate;
    private javax.swing.Timer clockTimer;

    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("hh:mm:ss a", Locale.ENGLISH);
    private static final DateTimeFormatter DAY_FMT = DateTimeFormatter.ofPattern("EEEE", Locale.ENGLISH);
    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.ENGLISH);

    private final String loggedUsername;
    private final boolean adminUser;
    private final String loggedName;

    public DashboardFrame(String receptionistName) {
        this(receptionistName, null);
    }

    public DashboardFrame(String receptionistName, String username) {
        this.loggedName = receptionistName;
        this.loggedUsername = username;
        this.adminUser = new service.AuthenticationService().isAdmin(username);
        initComponents();
        arrangeLayout();
        startClock();
        setActiveButton(btnDashboard);

        btnDashboard.setIcon(
                new FlatSVGIcon("icons/dashboard.svg", 20, 20));
        btnMembers.setIcon(
                new FlatSVGIcon("icons/members.svg", 20, 20));
        btnTrainers.setIcon(
                new FlatSVGIcon("icons/trainers.svg", 20, 20));
        btnSessions.setIcon(
                new FlatSVGIcon("icons/sessions.svg", 20, 20));
        btnPayments.setIcon(
                new FlatSVGIcon("icons/payments.svg", 20, 20));
        btnEquipment.setIcon(
                new FlatSVGIcon("icons/equipment.svg", 20, 20));
        btnSearch.setIcon(
                new FlatSVGIcon("icons/search.svg", 20, 20));
        btnLogout.setIcon(
                new FlatSVGIcon("icons/logout.svg", 20, 20));

        btnprofile.setIcon(new FlatSVGIcon("icons/member-card.svg", 20, 20));
        setActiveButton(btnDashboard);
        pnlContent.setLayout(
                new java.awt.BorderLayout());

        DashboardPanel dp = new DashboardPanel();

        pnlContent.add(dp, java.awt.BorderLayout.CENTER);

        pnlContent.revalidate();

        pnlContent.repaint();

        setTitle(
                "GreenLeaf Fitness Center - Dashboard");
        setLocationRelativeTo(
                null);

        System.out.println(
                "Welcome, " + receptionistName);
    }

    private void arrangeLayout() {
        java.awt.Container cp = getContentPane();
        cp.removeAll();
        cp.setLayout(new java.awt.BorderLayout());

        pnlContent.removeAll();
        pnlContent.setLayout(new java.awt.BorderLayout());

        javax.swing.JPanel menu = new javax.swing.JPanel();
        menu.setLayout(new javax.swing.BoxLayout(menu, javax.swing.BoxLayout.Y_AXIS));
        menu.setOpaque(false);

        jLabel1.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
        menu.add(jLabel1);
        menu.add(javax.swing.Box.createVerticalStrut(20));

        java.util.List<javax.swing.JButton> items = new java.util.ArrayList<>(java.util.Arrays.asList(
                btnDashboard, btnMembers, btnTrainers, btnSessions,
                btnEquipment, btnPayments, btnSearch));

        if (adminUser) {
            items.add(btnprofile);
        }
        for (javax.swing.JButton b : items) {
            styleMenuButton(b);
            menu.add(b);
            menu.add(javax.swing.Box.createVerticalStrut(10));
        }

        styleMenuButton(btnLogout);
        applyMenuStyle(btnLogout, LOGOUT_BG, LOGOUT_TEXT, LOGOUT_HOVER, LOGOUT_PRESSED);
        jLabel1.setForeground(java.awt.Color.BLACK);
        jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 16));
        javax.swing.JPanel sidebar = new javax.swing.JPanel(new java.awt.BorderLayout());
        sidebar.setBackground(SIDEBAR_BG);
        sidebar.setBorder(javax.swing.BorderFactory.createEmptyBorder(24, 16, 20, 16));
        sidebar.setPreferredSize(new java.awt.Dimension(220, 100));
        sidebar.add(menu, java.awt.BorderLayout.NORTH);
        javax.swing.JPanel bottom = new javax.swing.JPanel();
        bottom.setLayout(new javax.swing.BoxLayout(bottom, javax.swing.BoxLayout.Y_AXIS));
        bottom.setOpaque(false);

        javax.swing.JPanel clockCard = buildClockCard();
        clockCard.setOpaque(false);
        clockCard.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
        clockCard.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, clockCard.getPreferredSize().height));

        bottom.add(clockCard);
        bottom.add(javax.swing.Box.createVerticalStrut(14));
        bottom.add(btnLogout);

        sidebar.add(bottom, java.awt.BorderLayout.SOUTH);

        cp.add(sidebar, java.awt.BorderLayout.WEST);
        cp.add(pnlContent, java.awt.BorderLayout.CENTER);

        setMinimumSize(new java.awt.Dimension(1000, 650));
        setSize(1250, 780);
    }

    private javax.swing.JPanel buildClockCard() {
        javax.swing.JPanel card = new javax.swing.JPanel();
        card.setOpaque(false);
        card.setLayout(new javax.swing.BoxLayout(card, javax.swing.BoxLayout.Y_AXIS));
        card.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 12, 14, 12));

        lblTime = new javax.swing.JLabel("00:00:00 AM");
        lblTime.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 22));
        lblTime.setForeground(java.awt.Color.BLACK);
        lblTime.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);

        lblDay = new javax.swing.JLabel("Day");
        lblDay.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        lblDay.setForeground(java.awt.Color.BLACK);
        lblDay.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);

        lblDate = new javax.swing.JLabel("Date");
        lblDate.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        lblDate.setForeground(java.awt.Color.BLACK);
        lblDate.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);

        card.add(lblTime);
        card.add(javax.swing.Box.createVerticalStrut(4));
        card.add(lblDay);
        card.add(lblDate);

        updateClock();
        return card;
    }

    private void updateClock() {
        LocalDateTime now = LocalDateTime.now();
        lblTime.setText(now.format(TIME_FMT));
        lblDay.setText(now.format(DAY_FMT));
        lblDate.setText(now.format(DATE_FMT));
    }

    private void startClock() {
        clockTimer = new javax.swing.Timer(1000, e -> updateClock());
        clockTimer.setInitialDelay(0);
        clockTimer.start();
    }

    @Override
    public void dispose() {
        if (clockTimer != null) {
            clockTimer.stop();
        }
        super.dispose();
    }

    private void styleMenuButton(javax.swing.JButton b) {
        b.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
        b.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        b.setIconTextGap(12);
        b.setFocusPainted(false);
        java.awt.Dimension d = new java.awt.Dimension(Integer.MAX_VALUE, 44);
        b.setMaximumSize(d);
        b.setPreferredSize(new java.awt.Dimension(180, 44));
    }

    private static final java.awt.Color SIDEBAR_BG = new java.awt.Color(240, 253, 244);
    private static final java.awt.Color MENU_COLOR = new java.awt.Color(187, 247, 208);
    private static final java.awt.Color MENU_TEXT = new java.awt.Color(20, 83, 45);
    private static final java.awt.Color MENU_HOVER = new java.awt.Color(134, 239, 172);
    private static final java.awt.Color MENU_PRESSED = new java.awt.Color(74, 222, 128);
    private static final java.awt.Color MENU_ACTIVE = new java.awt.Color(21, 128, 61);
    private static final java.awt.Color MENU_ACTIVE_TXT = java.awt.Color.WHITE;

    private static final java.awt.Color LOGOUT_BG = new java.awt.Color(220, 38, 38);
    private static final java.awt.Color LOGOUT_TEXT = java.awt.Color.WHITE;
    private static final java.awt.Color LOGOUT_HOVER = new java.awt.Color(220, 38, 38);
    private static final java.awt.Color LOGOUT_PRESSED = new java.awt.Color(185, 28, 28);

    private static String hex(java.awt.Color c) {
        return String.format("#%02x%02x%02x", c.getRed(), c.getGreen(), c.getBlue());
    }

    private void applyMenuStyle(javax.swing.JButton b, java.awt.Color bg, java.awt.Color fg,
            java.awt.Color hover, java.awt.Color pressed) {
        b.setBackground(bg);
        b.setForeground(fg);
        b.putClientProperty("FlatLaf.style",
                "background: " + hex(bg) + "; "
                + "foreground: " + hex(fg) + "; "
                + "borderColor: " + hex(bg) + "; "
                + "hoverBackground: " + hex(hover) + "; "
                + "hoverBorderColor: " + hex(hover) + "; "
                + "hoverForeground: #ffffff; "
                + "pressedBackground: " + hex(pressed) + "; "
                + "focusedBorderColor: " + hex(bg) + "; "
                + "focusWidth: 0; arc: 16; margin: 0,16,0,12");
    }

    private void setActiveButton(javax.swing.JButton activeButton) {

        java.util.List<javax.swing.JButton> buttons = new java.util.ArrayList<>(java.util.Arrays.asList(
                btnDashboard, btnMembers, btnTrainers, btnSessions,
                btnPayments, btnEquipment, btnSearch));
        if (btnprofile != null) {
            buttons.add(btnprofile);
        }

        for (javax.swing.JButton button : buttons) {
            if (button == activeButton) {
                applyTabStyle(button, MENU_ACTIVE, MENU_ACTIVE_TXT,
                        MENU_ACTIVE, MENU_ACTIVE_TXT, MENU_ACTIVE);
            } else {
                applyTabStyle(button, MENU_COLOR, MENU_TEXT,
                        MENU_HOVER, MENU_TEXT, MENU_PRESSED);
            }
        }
    }

    private void applyTabStyle(javax.swing.JButton b, java.awt.Color bg, java.awt.Color fg,
            java.awt.Color hoverBg, java.awt.Color hoverFg, java.awt.Color pressed) {
        b.setBackground(bg);
        b.setForeground(fg);
        b.putClientProperty("FlatLaf.style",
                "background: " + hex(bg) + "; "
                + "foreground: " + hex(fg) + "; "
                + "borderColor: " + hex(bg) + "; "
                + "hoverBackground: " + hex(hoverBg) + "; "
                + "hoverBorderColor: " + hex(hoverBg) + "; "
                + "hoverForeground: " + hex(hoverFg) + "; "
                + "pressedBackground: " + hex(pressed) + "; "
                + "focusedBorderColor: " + hex(bg) + "; "
                + "focusWidth: 0; arc: 16; margin: 0,16,0,12");
        javax.swing.Icon icon = b.getIcon();
        if (icon instanceof FlatSVGIcon) {
            final java.awt.Color c = fg;
            ((FlatSVGIcon) icon).setColorFilter(new FlatSVGIcon.ColorFilter(x -> c));
        }
        b.repaint();
    }

    private void showAdminProfile() {
        setActiveButton(btnprofile);
        pnlContent.removeAll();
        pnlContent.setLayout(new java.awt.BorderLayout());

        pnlContent.add(new AdminProfilePanel(loggedUsername, loggedName),
                java.awt.BorderLayout.CENTER);

        pnlContent.revalidate();
        pnlContent.repaint();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        btnDashboard = new javax.swing.JButton();
        btnMembers = new javax.swing.JButton();
        btnTrainers = new javax.swing.JButton();
        btnSessions = new javax.swing.JButton();
        btnEquipment = new javax.swing.JButton();
        btnPayments = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        pnlContent = new javax.swing.JPanel();
        btnSearch = new javax.swing.JButton();
        btnprofile = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("GreenLeaf Fitness Center");

        btnDashboard.setText("Dashboard");
        btnDashboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDashboardActionPerformed(evt);
            }
        });

        btnMembers.setText("Members");
        btnMembers.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMembersActionPerformed(evt);
            }
        });

        btnTrainers.setText("Trainers");
        btnTrainers.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTrainersActionPerformed(evt);
            }
        });

        btnSessions.setText("Sessions");
        btnSessions.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSessionsActionPerformed(evt);
            }
        });

        btnEquipment.setText("Equipment");
        btnEquipment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEquipmentActionPerformed(evt);
            }
        });

        btnPayments.setText("Payment");
        btnPayments.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPaymentsActionPerformed(evt);
            }
        });

        btnLogout.setText("Logout");
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlContentLayout = new javax.swing.GroupLayout(pnlContent);
        pnlContent.setLayout(pnlContentLayout);
        pnlContentLayout.setHorizontalGroup(
            pnlContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 280, Short.MAX_VALUE)
        );
        pnlContentLayout.setVerticalGroup(
            pnlContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 310, Short.MAX_VALUE)
        );

        btnSearch.setText("Search");
        btnSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchActionPerformed(evt);
            }
        });

        btnprofile.setText("Admin Profile");
        btnprofile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnprofileActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnDashboard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnEquipment, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnMembers, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnTrainers, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnSessions, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnPayments, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnLogout, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnSearch, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnprofile, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 33, Short.MAX_VALUE)
                .addComponent(pnlContent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(19, 19, 19))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlContent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(18, 18, 18)
                        .addComponent(btnDashboard)
                        .addGap(12, 12, 12)
                        .addComponent(btnMembers)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnTrainers)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnSessions)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnEquipment)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnPayments)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnSearch)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnprofile)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnLogout)
                .addContainerGap(9, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        // TODO add your handling code here:
        int confirm = DialogUtil.confirm(this, "Are you sure you want to logout?", "Logout");

        if (confirm == javax.swing.JOptionPane.YES_OPTION) {
            new LoginFrame().setVisible(true);
            this.dispose();
        }
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void btnMembersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMembersActionPerformed
        // TODO add your handling code here:
        setActiveButton(btnMembers);
        pnlContent.removeAll();
        pnlContent.setLayout(new java.awt.BorderLayout());

        MemberPanel mp = new MemberPanel();
        pnlContent.add(mp, java.awt.BorderLayout.CENTER);

        pnlContent.revalidate();
        pnlContent.repaint();
    }//GEN-LAST:event_btnMembersActionPerformed

    private void btnTrainersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTrainersActionPerformed
        // TODO add your handling code here:
        setActiveButton(btnTrainers);
        pnlContent.removeAll();
        pnlContent.setLayout(new java.awt.BorderLayout());

        TrainerPanel tp = new TrainerPanel();

        pnlContent.add(tp, java.awt.BorderLayout.CENTER);

        pnlContent.revalidate();
        pnlContent.repaint();

    }//GEN-LAST:event_btnTrainersActionPerformed

    private void btnSessionsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSessionsActionPerformed
        // TODO add your handling code here:
        setActiveButton(btnSessions);
        pnlContent.removeAll();
        pnlContent.setLayout(new java.awt.BorderLayout());

        SessionPanel sp = new SessionPanel();
        pnlContent.add(sp, java.awt.BorderLayout.CENTER);

        pnlContent.revalidate();
        pnlContent.repaint();
    }//GEN-LAST:event_btnSessionsActionPerformed

    private void btnEquipmentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEquipmentActionPerformed
        // TODO add your handling code here:
        setActiveButton(btnEquipment);
        pnlContent.removeAll();
        pnlContent.setLayout(new java.awt.BorderLayout());

        EquipmentPanel ep = new EquipmentPanel();
        pnlContent.add(ep, java.awt.BorderLayout.CENTER);

        pnlContent.revalidate();
        pnlContent.repaint();
    }//GEN-LAST:event_btnEquipmentActionPerformed

    private void btnPaymentsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPaymentsActionPerformed
        // TODO add your handling code here:
        setActiveButton(btnPayments);
        pnlContent.removeAll();
        pnlContent.setLayout(new java.awt.BorderLayout());

        PaymentPanel pp = new PaymentPanel();
        pnlContent.add(pp, java.awt.BorderLayout.CENTER);

        pnlContent.revalidate();
        pnlContent.repaint();
    }//GEN-LAST:event_btnPaymentsActionPerformed

    private void btnDashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDashboardActionPerformed
        // TODO add your handling code here:
        setActiveButton(btnDashboard);
        pnlContent.removeAll();

        pnlContent.setLayout(new java.awt.BorderLayout());

        DashboardPanel dp = new DashboardPanel();

        pnlContent.add(dp, java.awt.BorderLayout.CENTER);

        pnlContent.revalidate();
        pnlContent.repaint();
    }//GEN-LAST:event_btnDashboardActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        // TODO add your handling code here:
        setActiveButton(btnSearch);
        pnlContent.removeAll();
        pnlContent.setLayout(new java.awt.BorderLayout());

        SearchPanel sp = new SearchPanel();
        pnlContent.add(sp, java.awt.BorderLayout.CENTER);

        pnlContent.revalidate();
        pnlContent.repaint();
    }//GEN-LAST:event_btnSearchActionPerformed

    private void btnprofileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnprofileActionPerformed
        // TODO add your handling code here:
        showAdminProfile();
    }//GEN-LAST:event_btnprofileActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;

                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(DashboardFrame.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(DashboardFrame.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(DashboardFrame.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(DashboardFrame.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;

                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(DashboardFrame.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(DashboardFrame.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(DashboardFrame.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(DashboardFrame.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new DashboardFrame("Admin").setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDashboard;
    private javax.swing.JButton btnEquipment;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnMembers;
    private javax.swing.JButton btnPayments;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnSessions;
    private javax.swing.JButton btnTrainers;
    private javax.swing.JButton btnprofile;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel pnlContent;
    // End of variables declaration//GEN-END:variables
}
