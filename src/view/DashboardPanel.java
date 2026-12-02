package view;

import config.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.formdev.flatlaf.extras.FlatSVGIcon;

public class DashboardPanel extends javax.swing.JPanel {

    public DashboardPanel() {
        initComponents();
        remove(jPanel2);
        add(pnlTrainers2);
        loadDashboardCounts();
        styleMemberCard();
        styleTrainerCard();
        styleSessionCard();
        styleEquipmentCard();
        lblMemberIcon.setIcon(coloredIcon("icons/member-card.svg", new java.awt.Color(22, 101, 52)));
        lblTrainerIcon2.setIcon(coloredIcon("icons/trainers.svg", new java.awt.Color(30, 64, 175)));
        lblSessionIcon.setIcon(coloredIcon("icons/sessions.svg", new java.awt.Color(91, 33, 182)));
        lblEquipmentIcon.setIcon(coloredIcon("icons/equipment.svg", new java.awt.Color(154, 52, 18)));
        pnlMembers.setBackground(new java.awt.Color(209, 250, 229));
        pnlTrainers2.setBackground(new java.awt.Color(219, 234, 254));
        pnlSessions.setBackground(new java.awt.Color(237, 233, 254));
        pnlEquipments.setBackground(new java.awt.Color(255, 237, 213));
        setupResponsiveCards();
        arrangeCards();
    }

    private static final int CARD_ICON_SIZE = 48;
    private FlatSVGIcon coloredIcon(String path, java.awt.Color color) {
        FlatSVGIcon icon = new FlatSVGIcon(path, CARD_ICON_SIZE, CARD_ICON_SIZE);
        icon.setColorFilter(new FlatSVGIcon.ColorFilter(c -> color));
        return icon;
    }

    private void setupResponsiveCards() {

        setupCard(pnlMembers, lblMemberIcon,
                lblMemberCount, lblMemberTitle);

        setupCard(pnlTrainers2, lblTrainerIcon2,
                lblTrainerCount2, lblTrainerTitle2);

        setupCard(pnlSessions, lblSessionIcon,
                lblSessionCount, lblSessionTitle);

        setupCard(pnlEquipments, lblEquipmentIcon,
                lblEquipmentCount, lblEquipmentTitle);
    }

    private void setupCard(javax.swing.JPanel card,
            javax.swing.JLabel icon,
            javax.swing.JLabel count,
            javax.swing.JLabel title) {

        card.removeAll();
        card.setLayout(new java.awt.BorderLayout(12, 0));

        javax.swing.JPanel textPanel = new javax.swing.JPanel();
        textPanel.setOpaque(false);
        textPanel.setLayout(
                new javax.swing.BoxLayout(
                        textPanel, javax.swing.BoxLayout.Y_AXIS
                )
        );

        count.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
        title.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
        textPanel.add(javax.swing.Box.createVerticalGlue());
        textPanel.add(count);
        textPanel.add(javax.swing.Box.createVerticalStrut(5));
        textPanel.add(title);
        textPanel.add(javax.swing.Box.createVerticalGlue());

        javax.swing.JPanel content = new javax.swing.JPanel(
                new java.awt.BorderLayout(12, 0)
        );
        content.setOpaque(false);
        content.setBorder(
                javax.swing.BorderFactory.createEmptyBorder(15, 20, 15, 20)
        );

        content.add(textPanel, java.awt.BorderLayout.CENTER);
        javax.swing.JPanel iconBox = new javax.swing.JPanel(new java.awt.GridBagLayout());
        iconBox.setOpaque(false);
        iconBox.add(icon);   
        content.add(iconBox, java.awt.BorderLayout.EAST);

        card.add(content, java.awt.BorderLayout.CENTER);
        card.revalidate();
        card.repaint();
    }

    private void arrangeCards() {
        removeAll();
        setLayout(new java.awt.BorderLayout(0, 16));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 24, 24, 24));

        javax.swing.JLabel heading = new javax.swing.JLabel("Dashboard Overview");
        heading.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 22));
        heading.setForeground(new java.awt.Color(22, 101, 52));

        javax.swing.JPanel cards = new javax.swing.JPanel(new java.awt.GridLayout(1, 4, 16, 0));
        cards.setOpaque(false);
        cards.setPreferredSize(new java.awt.Dimension(100, 130));
        cards.add(pnlMembers);
        cards.add(pnlTrainers2);
        cards.add(pnlSessions);
        cards.add(pnlEquipments);

        pnlMembers.setBorder(null);
        pnlTrainers2.setBorder(null);
        pnlSessions.setBorder(null);
        pnlEquipments.setBorder(null);

        java.awt.Font big = new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 40);
        lblMemberCount.setFont(big);
        lblTrainerCount2.setFont(big);
        lblSessionCount.setFont(big);
        lblEquipmentCount.setFont(big);
        
        ChartPanel membersChart = new ChartPanel("Members by Membership Type", ChartPanel.Type.BAR);
        membersChart.setData(loadGroupCounts("SELECT membershipType, COUNT(*) FROM members GROUP BY membershipType"));

        ChartPanel sessionsChart = new ChartPanel("Sessions by Type", ChartPanel.Type.DONUT);
        sessionsChart.setData(loadGroupCounts("SELECT sessionType, COUNT(*) FROM sessions GROUP BY sessionType"));

        javax.swing.JPanel charts = new javax.swing.JPanel(new java.awt.GridLayout(1, 2, 16, 0));
        charts.setOpaque(false);
        charts.add(membersChart);
        charts.add(sessionsChart);

        javax.swing.JPanel body = new javax.swing.JPanel(new java.awt.BorderLayout(0, 16));
        body.setOpaque(false);
        body.add(cards, java.awt.BorderLayout.NORTH);
        body.add(charts, java.awt.BorderLayout.CENTER);

        add(heading, java.awt.BorderLayout.NORTH);
        add(body, java.awt.BorderLayout.CENTER);
        revalidate();
        repaint();
    }
    
     private java.util.Map<String, Integer> loadGroupCounts(String sql) {
        java.util.Map<String, Integer> map = new java.util.LinkedHashMap<>();
        try (Connection con = DBConnection.getConnection(); PreparedStatement pst = con.prepareStatement(sql); ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                String label = rs.getString(1);
                map.put(label == null || label.trim().isEmpty() ? "Other" : label.trim(), rs.getInt(2));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return map;
    }

    private void styleMemberCard() {
        pnlMembers.setBorder(null);
    }

    private void styleTrainerCard() {
        pnlTrainers2.setBorder(
                javax.swing.BorderFactory.createCompoundBorder(
                        javax.swing.BorderFactory.createLineBorder(
                                new java.awt.Color(255, 255, 255), 1
                        ),
                        javax.swing.BorderFactory.createEmptyBorder(15, 15, 15, 15)
                )
        );
    }

    private void styleSessionCard() {
        pnlSessions.setBorder(
                javax.swing.BorderFactory.createCompoundBorder(
                        javax.swing.BorderFactory.createLineBorder(
                                new java.awt.Color(255, 255, 255), 1
                        ),
                        javax.swing.BorderFactory.createEmptyBorder(15, 15, 15, 15)
                )
        );
    }

    private void styleEquipmentCard() {
        pnlEquipments.setBorder(
                javax.swing.BorderFactory.createCompoundBorder(
                        javax.swing.BorderFactory.createLineBorder(
                                new java.awt.Color(255, 255, 255), 1
                        ),
                        javax.swing.BorderFactory.createEmptyBorder(15, 15, 15, 15)
                )
        );
    }

    private int getCount(String tableName) {
        String sql = "SELECT COUNT(*) FROM " + tableName;

        try (Connection con = DBConnection.getConnection(); PreparedStatement pst = con.prepareStatement(sql); ResultSet rs = pst.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }

    private void loadDashboardCounts() {
        lblMemberCount.setText(String.valueOf(getCount("members")));
        lblTrainerCount2.setText(String.valueOf(getCount("trainers")));
        lblSessionCount.setText(String.valueOf(getCount("sessions")));
        lblEquipmentCount.setText(String.valueOf(getCount("equipment")));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlSessions = new RoundedPanel();
        lblSessionTitle = new javax.swing.JLabel();
        lblSessionCount = new javax.swing.JLabel();
        lblSessionIcon = new javax.swing.JLabel();
        pnlMembers = new RoundedPanel();
        lblMemberCount = new javax.swing.JLabel();
        lblMemberTitle = new javax.swing.JLabel();
        lblMemberIcon = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        pnlTrainers2 = new RoundedPanel();
        lblTrainerCount2 = new javax.swing.JLabel();
        lblTrainerTitle2 = new javax.swing.JLabel();
        lblTrainerIcon2 = new javax.swing.JLabel();
        pnlEquipments = new RoundedPanel();
        lblEquipmentTitle = new javax.swing.JLabel();
        lblEquipmentCount = new javax.swing.JLabel();
        lblEquipmentIcon = new javax.swing.JLabel();

        setLayout(new java.awt.GridLayout(2, 2));

        pnlSessions.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));
        pnlSessions.setPreferredSize(new java.awt.Dimension(180, 120));

        lblSessionTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblSessionTitle.setForeground(new java.awt.Color(91, 33, 182));
        lblSessionTitle.setText("Sessions");

        lblSessionCount.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblSessionCount.setForeground(new java.awt.Color(91, 33, 182));
        lblSessionCount.setText("12");

        javax.swing.GroupLayout pnlSessionsLayout = new javax.swing.GroupLayout(pnlSessions);
        pnlSessions.setLayout(pnlSessionsLayout);
        pnlSessionsLayout.setHorizontalGroup(
            pnlSessionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSessionsLayout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addGroup(pnlSessionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblSessionTitle)
                    .addComponent(lblSessionCount, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(244, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlSessionsLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblSessionIcon)
                .addGap(64, 64, 64))
        );
        pnlSessionsLayout.setVerticalGroup(
            pnlSessionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlSessionsLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(lblSessionIcon)
                .addGap(36, 36, 36)
                .addComponent(lblSessionCount)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblSessionTitle)
                .addContainerGap(48, Short.MAX_VALUE))
        );

        add(pnlSessions);

        pnlMembers.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));
        pnlMembers.setPreferredSize(new java.awt.Dimension(180, 120));

        lblMemberCount.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblMemberCount.setForeground(new java.awt.Color(22, 101, 52));
        lblMemberCount.setText("120");

        lblMemberTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblMemberTitle.setForeground(new java.awt.Color(22, 101, 52));
        lblMemberTitle.setText("Members");

        lblMemberIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout pnlMembersLayout = new javax.swing.GroupLayout(pnlMembers);
        pnlMembers.setLayout(pnlMembersLayout);
        pnlMembersLayout.setHorizontalGroup(
            pnlMembersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMembersLayout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addGroup(pnlMembersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblMemberTitle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblMemberCount, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(247, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlMembersLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblMemberIcon)
                .addGap(54, 54, 54))
        );
        pnlMembersLayout.setVerticalGroup(
            pnlMembersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMembersLayout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addComponent(lblMemberIcon)
                .addGap(18, 18, 18)
                .addComponent(lblMemberCount)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblMemberTitle)
                .addContainerGap(51, Short.MAX_VALUE))
        );

        add(pnlMembers);

        pnlTrainers2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));
        pnlTrainers2.setPreferredSize(new java.awt.Dimension(180, 120));

        lblTrainerCount2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTrainerCount2.setForeground(new java.awt.Color(30, 64, 175));
        lblTrainerCount2.setText("8");

        lblTrainerTitle2.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblTrainerTitle2.setForeground(new java.awt.Color(30, 64, 175));
        lblTrainerTitle2.setText("Trainers");

        javax.swing.GroupLayout pnlTrainers2Layout = new javax.swing.GroupLayout(pnlTrainers2);
        pnlTrainers2.setLayout(pnlTrainers2Layout);
        pnlTrainers2Layout.setHorizontalGroup(
            pnlTrainers2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlTrainers2Layout.createSequentialGroup()
                .addContainerGap(237, Short.MAX_VALUE)
                .addComponent(lblTrainerIcon2, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(77, 77, 77))
            .addGroup(pnlTrainers2Layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addGroup(pnlTrainers2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTrainerCount2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTrainerTitle2))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlTrainers2Layout.setVerticalGroup(
            pnlTrainers2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTrainers2Layout.createSequentialGroup()
                .addContainerGap(37, Short.MAX_VALUE)
                .addComponent(lblTrainerIcon2, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTrainerCount2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTrainerTitle2)
                .addGap(48, 48, 48))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 350, Short.MAX_VALUE)
            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(pnlTrainers2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 350, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 174, Short.MAX_VALUE)
            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(pnlTrainers2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 174, Short.MAX_VALUE))
        );

        add(jPanel2);

        pnlEquipments.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));
        pnlEquipments.setPreferredSize(new java.awt.Dimension(180, 120));

        lblEquipmentTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblEquipmentTitle.setForeground(new java.awt.Color(154, 52, 18));
        lblEquipmentTitle.setText("Equipment");

        lblEquipmentCount.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblEquipmentCount.setForeground(new java.awt.Color(154, 52, 18));
        lblEquipmentCount.setText("25");

        javax.swing.GroupLayout pnlEquipmentsLayout = new javax.swing.GroupLayout(pnlEquipments);
        pnlEquipments.setLayout(pnlEquipmentsLayout);
        pnlEquipmentsLayout.setHorizontalGroup(
            pnlEquipmentsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlEquipmentsLayout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(pnlEquipmentsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblEquipmentTitle)
                    .addComponent(lblEquipmentCount, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(233, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlEquipmentsLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblEquipmentIcon)
                .addGap(66, 66, 66))
        );
        pnlEquipmentsLayout.setVerticalGroup(
            pnlEquipmentsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlEquipmentsLayout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addComponent(lblEquipmentIcon)
                .addGap(18, 18, 18)
                .addComponent(lblEquipmentCount)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblEquipmentTitle)
                .addContainerGap(46, Short.MAX_VALUE))
        );

        add(pnlEquipments);
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel lblEquipmentCount;
    private javax.swing.JLabel lblEquipmentIcon;
    private javax.swing.JLabel lblEquipmentTitle;
    private javax.swing.JLabel lblMemberCount;
    private javax.swing.JLabel lblMemberIcon;
    private javax.swing.JLabel lblMemberTitle;
    private javax.swing.JLabel lblSessionCount;
    private javax.swing.JLabel lblSessionIcon;
    private javax.swing.JLabel lblSessionTitle;
    private javax.swing.JLabel lblTrainerCount2;
    private javax.swing.JLabel lblTrainerIcon2;
    private javax.swing.JLabel lblTrainerTitle2;
    private javax.swing.JPanel pnlEquipments;
    private javax.swing.JPanel pnlMembers;
    private javax.swing.JPanel pnlSessions;
    private javax.swing.JPanel pnlTrainers2;
    // End of variables declaration//GEN-END:variables
}
