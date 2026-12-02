package view;
import javax.swing.JOptionPane;
import service.MemberService;

public class MemberPanel extends javax.swing.JPanel {

    public MemberPanel() {
        initComponents();
        arrangeLayout();
        loadMembers();
    }

    private void loadMembers() {
        MemberService dao = new MemberService();
        tblMembers.setModel(dao.getAllMembers());
    }

    private void arrangeLayout() {
        LayoutUtil.crudScreen(this, "Members", 4,
                new javax.swing.JComponent[]{
                    jLabel1, txtMemberId,
                    jLabel3, txtMemberName,
                    jLabel6, txtAge,
                    jLabel8, cmbGender,
                    jLabel4, txtContact,
                    jLabel2, cmbType,
                    jLabel5, txtJoinDate,
                    jLabel7, txtTrainerID
                },
                new javax.swing.JButton[]{btnAdd, btnUpdate, btnDelete, btnClear},
                jScrollPane1);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtMemberName = new javax.swing.JTextField();
        txtMemberId = new javax.swing.JTextField();
        txtJoinDate = new javax.swing.JTextField();
        txtContact = new javax.swing.JTextField();
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblMembers = new javax.swing.JTable();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtAge = new javax.swing.JTextField();
        txtTrainerID = new javax.swing.JTextField();
        cmbType = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        cmbGender = new javax.swing.JComboBox<>();

        jLabel1.setText("Member ID");

        jLabel2.setText("Member Type");

        jLabel3.setText("Name");

        jLabel4.setText("Contact No.");

        jLabel5.setText("Join Date");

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

        tblMembers.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Member ID", "Name", "Age", "Gender", "Contact No.", "Membership Type", "Join Date", "Trainer ID"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblMembers.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblMembersMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblMembers);
        if (tblMembers.getColumnModel().getColumnCount() > 0) {
            tblMembers.getColumnModel().getColumn(0).setResizable(false);
            tblMembers.getColumnModel().getColumn(1).setResizable(false);
            tblMembers.getColumnModel().getColumn(2).setResizable(false);
            tblMembers.getColumnModel().getColumn(3).setResizable(false);
            tblMembers.getColumnModel().getColumn(4).setResizable(false);
            tblMembers.getColumnModel().getColumn(5).setResizable(false);
            tblMembers.getColumnModel().getColumn(6).setResizable(false);
            tblMembers.getColumnModel().getColumn(7).setResizable(false);
        }

        jLabel6.setText("Age");

        jLabel7.setText("Trainer ID");

        cmbType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-:-", "Daily", "Weekly", "Monthly", "Quarterly", "Half Yearly", "Yearly", "Student", "VIP / Premium" }));

        jLabel8.setText("Gender");

        cmbGender.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-:-", "Male", "Female" }));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7)
                    .addComponent(jLabel5)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGap(171, 171, 171)
                                .addComponent(cmbType, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1)
                                    .addComponent(jLabel3))
                                .addGap(96, 96, 96)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel8)))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(9, 9, 9)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(txtJoinDate, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtMemberName, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtTrainerID, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(50, 50, 50)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(txtContact, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtAge, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addGap(53, 53, 53)
                                        .addComponent(cmbGender, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                        .addGap(99, 99, 99)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnAdd, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnUpdate, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnDelete, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnClear, javax.swing.GroupLayout.Alignment.TRAILING))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(23, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 522, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(60, 60, 60)
                    .addComponent(txtMemberId, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(380, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(52, 52, 52)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2))
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAdd)
                    .addComponent(cmbType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(btnUpdate))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtMemberName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtContact, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addComponent(btnDelete)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnClear)))
                .addGap(0, 0, 0)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtJoinDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtAge, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTrainerID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbGender, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 61, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 297, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(90, 90, 90)
                    .addComponent(txtMemberId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(598, Short.MAX_VALUE)))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        // TODO add your handling code here:
        try {
            if (txtMemberName.getText().trim().isEmpty()
                    || txtAge.getText().trim().isEmpty()
                    || txtContact.getText().trim().isEmpty()
                    || txtJoinDate.getText().trim().isEmpty()
                    || txtTrainerID.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Please fill all fields!");
                return;
            }
            String name = txtMemberName.getText();
            int age = Integer.parseInt(txtAge.getText());
            String gender = cmbGender.getSelectedItem().toString();
            String contact = txtContact.getText();
            String membershipType = cmbType.getSelectedItem().toString();
            String joinDate = txtJoinDate.getText();
            int trainerID = Integer.parseInt(txtTrainerID.getText());

            MemberService dao = new MemberService();

            if (dao.addMember(name, age, gender, contact,
                    membershipType, joinDate, trainerID)) {

                javax.swing.JOptionPane.showMessageDialog(this,
                        "Member Added Successfully!");

                loadMembers();
                btnClearActionPerformed(null);

            } else {
                javax.swing.JOptionPane.showMessageDialog(this,
                        "Failed to Add Member!");
            }

        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Age and Trainer ID must be numbers!");
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        // TODO add your handling code here:
        try {
            if (txtMemberId.getText().trim().isEmpty()
                    || txtMemberName.getText().trim().isEmpty()
                    || txtAge.getText().trim().isEmpty()
                    || txtContact.getText().trim().isEmpty()
                    || txtJoinDate.getText().trim().isEmpty()
                    || txtTrainerID.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Please fill all fields!");
                return;
            }

            if (Integer.parseInt(txtAge.getText()) <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Age must be greater than 0!");
                return;
            }

            if (!txtContact.getText().matches("[0-9]{10}")) {
                JOptionPane.showMessageDialog(this,
                        "Contact number must contain 10 digits!");
                return;
            }
            int memberID = Integer.parseInt(txtMemberId.getText());
            String name = txtMemberName.getText();
            int age = Integer.parseInt(txtAge.getText());
            String gender = cmbGender.getSelectedItem().toString();
            String contact = txtContact.getText();
            String membershipType = cmbType.getSelectedItem().toString();
            String joinDate = txtJoinDate.getText();
            int trainerID = Integer.parseInt(txtTrainerID.getText());

            MemberService dao = new MemberService();

            if (dao.updateMember(memberID, name, age, gender,
                    contact, membershipType, joinDate, trainerID)) {

                javax.swing.JOptionPane.showMessageDialog(this,
                        "Member Updated Successfully!");

                loadMembers();

            } else {
                javax.swing.JOptionPane.showMessageDialog(this,
                        "Member Update Failed!");
            }

        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Please enter valid ID, Age and Trainer ID!");
        } catch (IllegalArgumentException e) {
            javax.swing.JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        // TODO add your handling code here:
        try {
            if (txtMemberId.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please select a member first!");
                return;
            }

            int memberID = Integer.parseInt(txtMemberId.getText());

            if (memberID <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Please enter a valid Member ID!");
                return;
            }

            int confirm = javax.swing.JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this member?",
                    "Confirm Delete",
                    javax.swing.JOptionPane.YES_NO_OPTION
            );

            if (confirm == javax.swing.JOptionPane.YES_OPTION) {

                MemberService dao = new MemberService();

                if (dao.deleteMember(memberID)) {

                    javax.swing.JOptionPane.showMessageDialog(this,
                            "Member Deleted Successfully!");

                    loadMembers();

                } else {
                    javax.swing.JOptionPane.showMessageDialog(this,
                            "Member Delete Failed!");
                }
            }

        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Please enter a valid Member ID!");
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void tblMembersMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblMembersMouseClicked
        // TODO add your handling code here:
        int row = tblMembers.getSelectedRow();

        if (row >= 0) {
            txtMemberId.setText(tblMembers.getValueAt(row, 0).toString());
            txtMemberName.setText(tblMembers.getValueAt(row, 1).toString());
            txtAge.setText(tblMembers.getValueAt(row, 2).toString());
            cmbGender.setSelectedItem(tblMembers.getValueAt(row, 3).toString());
            txtContact.setText(tblMembers.getValueAt(row, 4).toString());
            cmbType.setSelectedItem(tblMembers.getValueAt(row, 5).toString());
            txtJoinDate.setText(tblMembers.getValueAt(row, 6).toString());
            txtTrainerID.setText(tblMembers.getValueAt(row, 7).toString());
        }
    }//GEN-LAST:event_tblMembersMouseClicked

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        // TODO add your handling code here:
        txtMemberId.setText("");
        txtMemberName.setText("");
        txtAge.setText("");
        cmbGender.setSelectedIndex(0);
        txtContact.setText("");
        cmbType.setSelectedIndex(0);
        txtJoinDate.setText("");
        txtTrainerID.setText("");

        tblMembers.clearSelection();
    }//GEN-LAST:event_btnClearActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JComboBox<String> cmbGender;
    private javax.swing.JComboBox<String> cmbType;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblMembers;
    private javax.swing.JTextField txtAge;
    private javax.swing.JTextField txtContact;
    private javax.swing.JTextField txtJoinDate;
    private javax.swing.JTextField txtMemberId;
    private javax.swing.JTextField txtMemberName;
    private javax.swing.JTextField txtTrainerID;
    // End of variables declaration//GEN-END:variables
}
