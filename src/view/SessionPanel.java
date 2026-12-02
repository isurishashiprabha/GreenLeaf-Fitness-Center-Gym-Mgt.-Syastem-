package view;

import service.SessionService;
import javax.swing.JOptionPane;

public class SessionPanel extends javax.swing.JPanel {

    public SessionPanel() {
        initComponents();
        arrangeLayout();
        loadSessions();
    }

    private void loadSessions() {
        SessionService dao = new SessionService();
        tblTrainers.setModel(dao.getAllSessions());
    }

    private void arrangeLayout() {
        LayoutUtil.crudScreen(this, "Sessions", 3,
                new javax.swing.JComponent[]{
                    jLable1, txtSessionId,
                    jLabel4, txtMemberID,
                    jLabel3, txtTrainerID,
                    jLabel2, cmbSessionType,
                    jLabel5, txtSessionDate
                },
                new javax.swing.JButton[]{btnAdd, btnUpdate, btnDelete, btnClear},
                jScrollPane1);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLable1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtTrainerID = new javax.swing.JTextField();
        txtSessionId = new javax.swing.JTextField();
        txtSessionDate = new javax.swing.JTextField();
        txtMemberID = new javax.swing.JTextField();
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblTrainers = new javax.swing.JTable();
        cmbSessionType = new javax.swing.JComboBox<>();

        jLable1.setText("Session ID");

        jLabel2.setText("Session Type");

        jLabel3.setText("Trainer ID");

        jLabel4.setText("Member ID");

        jLabel5.setText("Session Date");

        btnAdd.setText("Add");
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });

        btnUpdate.setText("Update");
        btnUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateActionPerformed(evt);
            }
        });

        btnDelete.setText("Delete");
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });

        btnClear.setText("Clear");
        btnClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearActionPerformed(evt);
            }
        });

        tblTrainers.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Session ID", "Member ID", "Trainer ID", "Session Type", "Session Date"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblTrainers.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblTrainersMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblTrainers);
        if (tblTrainers.getColumnModel().getColumnCount() > 0) {
            tblTrainers.getColumnModel().getColumn(0).setResizable(false);
            tblTrainers.getColumnModel().getColumn(1).setResizable(false);
            tblTrainers.getColumnModel().getColumn(2).setResizable(false);
            tblTrainers.getColumnModel().getColumn(4).setResizable(false);
        }

        cmbSessionType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-:-", "Personal ", "Yoga ", "Cardio ", "Strength", "Zumba", "CrossFit", "Trial" }));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(50, 50, 50)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                        .addGap(171, 171, 171)
                                        .addComponent(cmbSessionType, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLable1)
                                            .addComponent(jLabel3))
                                        .addGap(96, 96, 96)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel4)
                                            .addComponent(jLabel2)))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGap(9, 9, 9)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(txtSessionDate, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtTrainerID, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(50, 50, 50)
                                        .addComponent(txtMemberID, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(99, 99, 99)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btnAdd, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(btnUpdate, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(btnDelete, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(btnClear, javax.swing.GroupLayout.Alignment.TRAILING)))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 510, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(23, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addGap(60, 60, 60)
                    .addComponent(txtSessionId, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(380, Short.MAX_VALUE)))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(52, 52, 52)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLable1)
                    .addComponent(jLabel2))
                .addGap(23, 23, 23)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAdd)
                    .addComponent(cmbSessionType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(btnUpdate))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtTrainerID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtMemberID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addComponent(btnDelete)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnClear)))
                .addGap(0, 0, 0)
                .addComponent(jLabel5)
                .addGap(18, 18, 18)
                .addComponent(txtSessionDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 297, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(135, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addGap(90, 90, 90)
                    .addComponent(txtSessionId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(598, Short.MAX_VALUE)))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 551, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 710, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        // TODO add your handling code here:
        try {
            if (txtMemberID.getText().trim().isEmpty()
                    || txtTrainerID.getText().trim().isEmpty()
                    || txtSessionDate.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Please fill all fields!");
                return;
            }

            int memberID = Integer.parseInt(txtMemberID.getText());
            int trainerID = Integer.parseInt(txtTrainerID.getText());

            String sessionType
                    = cmbSessionType.getSelectedItem().toString();

            String sessionDate = txtSessionDate.getText();

            if (memberID <= 0 || trainerID <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Member ID and Trainer ID must be greater than 0!");
                return;
            }

            SessionService dao = new SessionService();

            if (dao.addSession(memberID, trainerID,
                    sessionType, sessionDate)) {

                JOptionPane.showMessageDialog(this,
                        "Session Added Successfully!");

                loadSessions();

            } else {
                JOptionPane.showMessageDialog(this,
                        "Failed to Add Session!");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Member ID and Trainer ID must be numbers!");
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        // TODO add your handling code here:
        try {
            if (txtSessionId.getText().trim().isEmpty()
                    || txtMemberID.getText().trim().isEmpty()
                    || txtTrainerID.getText().trim().isEmpty()
                    || txtSessionDate.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(this, "Please fill all fields!");
                return;
            }

            int sessionID = Integer.parseInt(txtSessionId.getText());
            int memberID = Integer.parseInt(txtMemberID.getText());
            int trainerID = Integer.parseInt(txtTrainerID.getText());
            String sessionType = cmbSessionType.getSelectedItem().toString();
            String sessionDate = txtSessionDate.getText();

            if (sessionID <= 0 || memberID <= 0 || trainerID <= 0) {
                JOptionPane.showMessageDialog(this, "IDs must be greater than 0!");
                return;
            }

            SessionService dao = new SessionService();

            if (dao.updateSession(sessionID, memberID, trainerID,
                    sessionType, sessionDate)) {
                JOptionPane.showMessageDialog(this, "Session Updated Successfully!");
                loadSessions();
            } else {
                JOptionPane.showMessageDialog(this, "Session Update Failed!");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid IDs!");
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }

    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        // TODO add your handling code here:
        try {
            int sessionID = Integer.parseInt(txtSessionId.getText());

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to delete this session?",
                    "Confirm Delete", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                SessionService dao = new SessionService();
                if (dao.deleteSession(sessionID)) {
                    JOptionPane.showMessageDialog(this, "Session Deleted Successfully!");
                    loadSessions();
                    btnClearActionPerformed(null);
                } else {
                    JOptionPane.showMessageDialog(this, "Session Delete Failed!");
                }
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please select a session first!");
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        // TODO add your handling code here:
        txtSessionId.setText("");
        txtTrainerID.setText("");
        txtMemberID.setText("");
        cmbSessionType.setSelectedIndex(0);
        txtSessionDate.setText("");

        tblTrainers.clearSelection();
    }//GEN-LAST:event_btnClearActionPerformed

    private void tblTrainersMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblTrainersMouseClicked
        // TODO add your handling code here:
        int row = tblTrainers.getSelectedRow();

        if (row >= 0) {
            txtSessionId.setText(tblTrainers.getValueAt(row, 0).toString());
            txtMemberID.setText(tblTrainers.getValueAt(row, 1).toString());
            txtTrainerID.setText(tblTrainers.getValueAt(row, 2).toString());
            cmbSessionType.setSelectedItem(tblTrainers.getValueAt(row, 3).toString());
            txtSessionDate.setText(tblTrainers.getValueAt(row, 4).toString());
        }
    }//GEN-LAST:event_tblTrainersMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JComboBox<String> cmbSessionType;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLable1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblTrainers;
    private javax.swing.JTextField txtMemberID;
    private javax.swing.JTextField txtSessionDate;
    private javax.swing.JTextField txtSessionId;
    private javax.swing.JTextField txtTrainerID;
    // End of variables declaration//GEN-END:variables
}
