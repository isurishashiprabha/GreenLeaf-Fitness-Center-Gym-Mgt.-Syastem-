package view;
import javax.swing.JOptionPane;
import config.DBConnection;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class SearchPanel extends javax.swing.JPanel {

    public SearchPanel() {
        initComponents();
        arrangeLayout();
    }

    private void arrangeLayout() {
        removeAll();
        setLayout(new java.awt.BorderLayout(0, 16));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 24, 20, 24));

        jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 22));
        jLabel1.setForeground(new java.awt.Color(22, 101, 52));

        RoundedPanel bar = new RoundedPanel();
        bar.setBackground(java.awt.Color.WHITE);
        bar.setLayout(new java.awt.GridBagLayout());
        bar.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 18, 16, 18));

        java.awt.GridBagConstraints c = new java.awt.GridBagConstraints();
        c.gridy = 0;
        c.fill = java.awt.GridBagConstraints.HORIZONTAL;
        c.insets = new java.awt.Insets(0, 6, 0, 6);

        cmbSearchType.setPreferredSize(new java.awt.Dimension(170, 36));
        c.gridx = 0; c.weightx = 0;
        bar.add(cmbSearchType, c);

        txtSearch.setPreferredSize(new java.awt.Dimension(200, 36));
        txtSearch.putClientProperty("JTextField.placeholderText", "Type a name, ID, number ...");
        c.gridx = 1; c.weightx = 1.0;
        bar.add(txtSearch, c);

        btnSearch.setPreferredSize(new java.awt.Dimension(120, 36));
        c.gridx = 2; c.weightx = 0;
        bar.add(btnSearch, c);

        txtSearch.addActionListener(e -> btnSearchActionPerformed(e));

        javax.swing.JPanel north = new javax.swing.JPanel(new java.awt.BorderLayout(0, 12));
        north.setOpaque(false);
        north.add(jLabel1, java.awt.BorderLayout.NORTH);
        north.add(bar, java.awt.BorderLayout.CENTER);

        tblSearchResults.setModel(new DefaultTableModel());
        LayoutUtil.tidyTable(jScrollPane1);

        add(north, java.awt.BorderLayout.NORTH);
        add(jScrollPane1, java.awt.BorderLayout.CENTER);
        revalidate();
        repaint();
    }
    private String getSearchColumn(String searchType) {
    switch (searchType) {
        case "Members":
            return "CONCAT_WS(' ', memberID, name, age, gender, contactNumber, membershipType, joinDate, trainerID)";

        case "Trainers":
            return "CONCAT_WS(' ', trainerID, " + dao.TrainerDAO.nameColumn() + ", contactNumber, specialization, sessionFee)";

        case "Sessions":
            return "CONCAT_WS(' ', sessionID, memberID, trainerID, sessionType, sessionDate)";

        case "Payments":
            return "CONCAT_WS(' ', paymentID, memberID, paymentMethod, sessionCost, equipmentCost, amount, paymentDate, paymentStatus)";

        case "Equipment":
            return "CONCAT_WS(' ', equipmentID, trainerID, equipmentName, quantity, category, purchaseDate)";

        default:
            return "''";
    }
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cmbSearchType = new javax.swing.JComboBox<>();
        txtSearch = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        btnSearch = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblSearchResults = new javax.swing.JTable();

        cmbSearchType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-:-", "Members", "Trainers", "Sessions", "Payments", "Equipment" }));

        jLabel1.setText("Search Records");

        btnSearch.setText("Search");
        btnSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchActionPerformed(evt);
            }
        });

        tblSearchResults.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblSearchResults);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cmbSearchType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnSearch))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 386, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(19, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbSearchType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1)
                    .addComponent(btnSearch))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        // TODO add your handling code here:
        String searchText = txtSearch.getText().trim();
        String searchType = cmbSearchType.getSelectedItem().toString();

        String tableName = "";

        switch (searchType) {
            case "Members":
                tableName = "members";
                break;
            case "Trainers":
                tableName = "trainers";
                break;
            case "Sessions":
                tableName = "sessions";
                break;
            case "Payments":
                tableName = "payments";
                break;
            case "Equipment":
                tableName = "equipment";
                break;
        }

        if (tableName.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select what to search (Members, Trainers, ...).");
            return;
        }

        String columnName = "*";

        String sql = "SELECT * FROM " + tableName;

        if (!searchText.isEmpty()) {
            sql += " WHERE CAST(" + getSearchColumn(searchType)
                    + " AS CHAR) LIKE ?";
        }

        try (Connection con = DBConnection.getConnection(); PreparedStatement pst = con.prepareStatement(sql)) {

            if (!searchText.isEmpty()) {
                pst.setString(1, "%" + searchText + "%");
            }

            ResultSet rs = pst.executeQuery();
            tblSearchResults.setModel(
                    new DefaultTableModel()
            );

            DefaultTableModel model
                    = (DefaultTableModel) tblSearchResults.getModel();

            ResultSetMetaData meta = rs.getMetaData();
            int columnCount = meta.getColumnCount();

            for (int i = 1; i <= columnCount; i++) {
                model.addColumn(meta.getColumnName(i));
            }

            while (rs.next()) {
                Object[] row = new Object[columnCount];

                for (int i = 1; i <= columnCount; i++) {
                    row[i - 1] = rs.getObject(i);
                }

                model.addRow(row);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }//GEN-LAST:event_btnSearchActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSearch;
    private javax.swing.JComboBox<String> cmbSearchType;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblSearchResults;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
