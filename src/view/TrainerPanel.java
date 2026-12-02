package view;
import javax.swing.JOptionPane;
import service.TrainerService;

public class TrainerPanel extends javax.swing.JPanel {

    public TrainerPanel() {
        initComponents();
        arrangeLayout();
        loadTrainers();
    }

    private void loadTrainers() {
        TrainerService dao = new TrainerService();
        tblTrainers.setModel(dao.getAllTrainers());
    }

    private void arrangeLayout() {
        LayoutUtil.crudScreen(this, "Trainers", 3,
                new javax.swing.JComponent[]{
                    jLable1, txtTrainerId,
                    jLabel3, txtTrainerName,
                    jLabel4, txtContact,
                    jLabel2, txtSpecialization,
                    jLabel5, txtSessionFee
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
        txtTrainerName = new javax.swing.JTextField();
        txtTrainerId = new javax.swing.JTextField();
        txtSessionFee = new javax.swing.JTextField();
        txtContact = new javax.swing.JTextField();
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblTrainers = new javax.swing.JTable();
        txtSpecialization = new javax.swing.JComboBox<>();

        jLable1.setText("Trainer ID");

        jLabel2.setText("Specialization");

        jLabel3.setText("Name");

        jLabel4.setText("Contact No.");

        jLabel5.setText("Session Fee");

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
                "Trainer ID", "Name", "Contact No.", "Specialization", "Session Fee"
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
            tblTrainers.getColumnModel().getColumn(3).setResizable(false);
            tblTrainers.getColumnModel().getColumn(4).setResizable(false);
        }

        txtSpecialization.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-:-", "Personal Training", "Strength ", "Cardio", "Yoga", "CrossFit", "Zumba", "Diet", "Physiotherapy", " " }));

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
                                        .addComponent(txtSpecialization, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                                            .addComponent(txtSessionFee, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtTrainerName, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(50, 50, 50)
                                        .addComponent(txtContact, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)))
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
                    .addComponent(txtTrainerId, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                    .addComponent(txtSpecialization, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(btnUpdate))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtTrainerName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtContact, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addComponent(btnDelete)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnClear)))
                .addGap(0, 0, 0)
                .addComponent(jLabel5)
                .addGap(18, 18, 18)
                .addComponent(txtSessionFee, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 297, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(135, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addGap(90, 90, 90)
                    .addComponent(txtTrainerId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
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
            .addGap(0, 725, Short.MAX_VALUE)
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
            if (txtTrainerName.getText().trim().isEmpty()
                    || txtContact.getText().trim().isEmpty()
                    || txtSessionFee.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Please fill all fields!");
                return;
            }

            if (!txtContact.getText().matches("[0-9]{10}")) {
                JOptionPane.showMessageDialog(this,
                        "Contact number must contain 10 digits!");
                return;
            }

            if (Double.parseDouble(txtSessionFee.getText()) <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Session Fee must be greater than 0!");
                return;
            }
            String name = txtTrainerName.getText();
            String contact = txtContact.getText();
            String specialization = txtSpecialization.getSelectedItem().toString();
            double sessionFee = Double.parseDouble(txtSessionFee.getText());

            TrainerService dao = new TrainerService();

            if (dao.addTrainer(name, contact, specialization, sessionFee)) {

                javax.swing.JOptionPane.showMessageDialog(this,
                        "Trainer Added Successfully!");
                loadTrainers();

            } else {
                javax.swing.JOptionPane.showMessageDialog(this,
                        "Failed to Add Trainer!");
            }

        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Session Fee must be a valid number!");
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void tblTrainersMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblTrainersMouseClicked
        // TODO add your handling code here:
        int row = tblTrainers.getSelectedRow();

        if (row >= 0) {
            txtTrainerId.setText(tblTrainers.getValueAt(row, 0).toString());
            txtTrainerName.setText(tblTrainers.getValueAt(row, 1).toString());
            txtContact.setText(tblTrainers.getValueAt(row, 2).toString());
            txtSpecialization.setSelectedItem(tblTrainers.getValueAt(row, 3).toString());
            txtSessionFee.setText(tblTrainers.getValueAt(row, 4).toString());
        }
    }//GEN-LAST:event_tblTrainersMouseClicked

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        // TODO add your handling code here:
        try {
            if (txtTrainerId.getText().trim().isEmpty()
                    || txtTrainerName.getText().trim().isEmpty()
                    || txtContact.getText().trim().isEmpty()
                    || txtSessionFee.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Please fill all fields!");
                return;
            }

            if (!txtContact.getText().matches("[0-9]{10}")) {
                JOptionPane.showMessageDialog(this,
                        "Contact number must contain 10 digits!");
                return;
            }

            int trainerID = Integer.parseInt(txtTrainerId.getText());
            double sessionFee = Double.parseDouble(txtSessionFee.getText());

            if (trainerID <= 0 || sessionFee <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Trainer ID and Session Fee must be greater than 0!");
                return;
            }

            String name = txtTrainerName.getText();
            String contact = txtContact.getText();
            String specialization = txtSpecialization.getSelectedItem().toString();

            TrainerService dao = new TrainerService();

            if (dao.updateTrainer(trainerID, name, contact,
                    specialization, sessionFee)) {

                JOptionPane.showMessageDialog(this,
                        "Trainer Updated Successfully!");
                loadTrainers();

            } else {
                JOptionPane.showMessageDialog(this,
                        "Trainer Update Failed!");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Please enter valid Trainer ID and Session Fee!");
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        // TODO add your handling code here:
        try {
            if (txtTrainerId.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please select a trainer first!");
                return;
            }

            int trainerID = Integer.parseInt(txtTrainerId.getText());

            if (trainerID <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Please enter a valid Trainer ID!");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this trainer?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                TrainerService dao = new TrainerService();

                if (dao.deleteTrainer(trainerID)) {
                    JOptionPane.showMessageDialog(this,
                            "Trainer Deleted Successfully!");
                    loadTrainers();
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Trainer Delete Failed!");
                }
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a valid Trainer ID!");
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        // TODO add your handling code here:
        txtTrainerId.setText("");
        txtTrainerName.setText("");
        txtContact.setText("");
        txtSpecialization.setSelectedIndex(0);
        txtSessionFee.setText("");

        tblTrainers.clearSelection();
    }//GEN-LAST:event_btnClearActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLable1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblTrainers;
    private javax.swing.JTextField txtContact;
    private javax.swing.JTextField txtSessionFee;
    private javax.swing.JComboBox<String> txtSpecialization;
    private javax.swing.JTextField txtTrainerId;
    private javax.swing.JTextField txtTrainerName;
    // End of variables declaration//GEN-END:variables
}
