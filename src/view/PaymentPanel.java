package view;

import javax.swing.JOptionPane;
import service.PaymentService;
import model.Payment;

public class PaymentPanel extends javax.swing.JPanel {

    public PaymentPanel() {
        initComponents();
        arrangeLayout();
        loadPayments();
        setupAutoAmount();
    }

    private void loadPayments() {
        PaymentService dao = new PaymentService();
        tblPayments.setModel(dao.getAllPayments());
    }

    private void setupAutoAmount() {
        txtAmount.setEditable(false);

        javax.swing.event.DocumentListener dl = new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                updateAmount();
            }

            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                updateAmount();
            }

            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                updateAmount();
            }
        };
        txtSessionCost.getDocument().addDocumentListener(dl);
        txtEquipmentCost.getDocument().addDocumentListener(dl);
        txtSessionCost.setEditable(false);
        txtPaymentDate.setText(java.time.LocalDate.now().toString());
        cmbPaymentStatus.setSelectedItem("Paid");

        txtMemberID.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                autoFillFromMember();
            }
        });
        txtMemberID.addActionListener(e -> autoFillFromMember());
    }

    private void updateAmount() {
        String s = txtSessionCost.getText().trim();
        String e = txtEquipmentCost.getText().trim();

        if (s.isEmpty() && e.isEmpty()) {
            txtAmount.setText("");
            return;
        }
        try {
            double session = s.isEmpty() ? 0 : Double.parseDouble(s);
            double equipment = e.isEmpty() ? 0 : Double.parseDouble(e);
            txtAmount.setText(String.valueOf(Math.round((session + equipment) * 100) / 100.0));
        } catch (NumberFormatException ex) {
            txtAmount.setText("");
        }
    }

    private void autoFillFromMember() {
        String id = txtMemberID.getText().trim();
        if (id.isEmpty()) {
            return;
        }
        try {
            int memberID = Integer.parseInt(id);
            double due = new PaymentService().calculateDueSessionCost(memberID);
            txtSessionCost.setText(String.valueOf(due));

            if (txtEquipmentCost.getText().trim().isEmpty()) {
                txtEquipmentCost.setText("0");
            }
            if (txtPaymentDate.getText().trim().isEmpty()) {
                txtPaymentDate.setText(java.time.LocalDate.now().toString());
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Member ID must be a number!");
        } catch (java.sql.SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Could not calculate session cost!");
        }
    }

    private void showReceiptFor(int paymentID, int memberID, String method,
            double sessionCost, double equipmentCost, double amount,
            String date, String status) {
        Payment p = new Payment(paymentID, memberID, amount, date, method,
                sessionCost, equipmentCost, status);
        new PaymentService().showReceipt(this, p);
    }

    private void arrangeLayout() {
        LayoutUtil.crudScreen(this, "Payments", 4,
                new javax.swing.JComponent[]{
                    jLable1, txtPaymentId,
                    jLabel3, txtMemberID,
                    jLabel2, cmbPaymentMethod,
                    jLabel1, cmbPaymentStatus,
                    jLabel6, txtSessionCost,
                    jLabel7, txtEquipmentCost,
                    jLabel4, txtAmount,
                    jLabel5, txtPaymentDate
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
        txtMemberID = new javax.swing.JTextField();
        txtPaymentId = new javax.swing.JTextField();
        txtPaymentDate = new javax.swing.JTextField();
        txtAmount = new javax.swing.JTextField();
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPayments = new javax.swing.JTable();
        cmbPaymentMethod = new javax.swing.JComboBox<>();
        cmbPaymentStatus = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtSessionCost = new javax.swing.JTextField();
        txtEquipmentCost = new javax.swing.JTextField();

        jLable1.setText("Payment ID");

        jLabel2.setText("Payment Method");

        jLabel3.setText("Member ID");

        jLabel4.setText("Amount");

        jLabel5.setText("Payment Date");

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

        tblPayments.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "PaymentID", "Member ID", "Amount", "Session Cost", "Equipment Cost", "Payment Date", "Payment Method", "Payment Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblPayments.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblPaymentsMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblPayments);
        if (tblPayments.getColumnModel().getColumnCount() > 0) {
            tblPayments.getColumnModel().getColumn(0).setResizable(false);
            tblPayments.getColumnModel().getColumn(1).setResizable(false);
            tblPayments.getColumnModel().getColumn(2).setResizable(false);
            tblPayments.getColumnModel().getColumn(3).setResizable(false);
            tblPayments.getColumnModel().getColumn(4).setResizable(false);
            tblPayments.getColumnModel().getColumn(5).setResizable(false);
            tblPayments.getColumnModel().getColumn(6).setResizable(false);
            tblPayments.getColumnModel().getColumn(7).setResizable(false);
        }

        cmbPaymentMethod.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-:-", "Cash", "Card", "Bank Transfer", "Online / QR Payment", "KOKO / MintPay" }));

        cmbPaymentStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-:-", "Paid", "Pending", "Partial", "Overdue", "Cancelled", "Refunded", " " }));

        jLabel1.setText("Payment Status");

        jLabel6.setText("Session Cost");

        jLabel7.setText("Equipment Cost");

        txtEquipmentCost.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtEquipmentCostActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                        .addContainerGap()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(txtSessionCost, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(cmbPaymentMethod, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtPaymentId, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtPaymentDate, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(34, 34, 34))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGap(62, 62, 62)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLable1)
                                            .addComponent(jLabel6)
                                            .addComponent(jLabel2)
                                            .addComponent(jLabel5))
                                        .addGap(63, 63, 63)))
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel7)
                                        .addComponent(jLabel4)
                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                            .addGap(14, 14, 14)
                                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                .addComponent(txtMemberID, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(txtEquipmentCost, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                            .addGap(15, 15, 15)
                                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(cmbPaymentStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(txtAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                    .addComponent(jLabel3)))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                .addGap(444, 444, 444)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(btnUpdate)
                                    .addComponent(btnDelete)
                                    .addComponent(btnClear)
                                    .addComponent(btnAdd))))
                        .addGap(0, 101, Short.MAX_VALUE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLable1))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtMemberID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPaymentId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtSessionCost, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtEquipmentCost, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(29, 29, 29)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(jLabel4))
                        .addGap(17, 17, 17)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cmbPaymentMethod, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtAmount, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(27, 27, 27))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnAdd)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(35, 35, 35)
                                .addComponent(btnUpdate)
                                .addGap(9, 9, 9)
                                .addComponent(btnDelete))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(96, 96, 96)
                                .addComponent(btnClear)))
                        .addGap(39, 39, 39)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cmbPaymentStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPaymentDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 297, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 666, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        // TODO add your handling code here:
        try {
            int memberID = Integer.parseInt(txtMemberID.getText());
            String paymentMethod = cmbPaymentMethod.getSelectedItem().toString();
            double sessionCost = Double.parseDouble(txtSessionCost.getText());
            double equipmentCost = Double.parseDouble(txtEquipmentCost.getText());
            double amount = Payment.calculateTotal(sessionCost, equipmentCost);
            String paymentDate = txtPaymentDate.getText();
            String paymentStatus = cmbPaymentStatus.getSelectedItem().toString();

            if (memberID <= 0 || sessionCost < 0 || equipmentCost < 0) {
                JOptionPane.showMessageDialog(this, "Please enter valid values!");
                return;
            }

            if (amount <= 0) {
                JOptionPane.showMessageDialog(this, "No pending amount for this member!");
                return;
            }

            PaymentService dao = new PaymentService();

            if (dao.addPayment(memberID, paymentMethod, sessionCost,
                    equipmentCost, amount, paymentDate, paymentStatus)) {

                JOptionPane.showMessageDialog(this, "Payment Added Successfully!");
                loadPayments();
                showReceiptFor(dao.getLastPaymentID(), memberID, paymentMethod,
                        sessionCost, equipmentCost, amount, paymentDate, paymentStatus);
            } else {
                JOptionPane.showMessageDialog(this, "Payment Add Failed!");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers!");
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, "Enter date in YYYY-MM-DD format!");
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        // TODO add your handling code here:
        try {
            int paymentID = Integer.parseInt(txtPaymentId.getText());
            int memberID = Integer.parseInt(txtMemberID.getText());

            String paymentMethod = cmbPaymentMethod.getSelectedItem().toString();
            double sessionCost = Double.parseDouble(txtSessionCost.getText());
            double equipmentCost = Double.parseDouble(txtEquipmentCost.getText());
            double amount = sessionCost + equipmentCost;
            String paymentDate = txtPaymentDate.getText();
            String paymentStatus = cmbPaymentStatus.getSelectedItem().toString();

            if (paymentID <= 0 || memberID <= 0
                    || sessionCost < 0 || equipmentCost < 0) {
                JOptionPane.showMessageDialog(this, "Please enter valid values!");
                return;
            }

            PaymentService dao = new PaymentService();

            if (dao.updatePayment(paymentID, memberID, paymentMethod,
                    sessionCost, equipmentCost, amount,
                    paymentDate, paymentStatus)) {

                JOptionPane.showMessageDialog(this, "Payment Updated Successfully!");
                loadPayments();
                showReceiptFor(paymentID, memberID, paymentMethod,
                        sessionCost, equipmentCost, amount, paymentDate, paymentStatus);
            } else {
                JOptionPane.showMessageDialog(this, "Payment Update Failed!");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers!");
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, "Enter date in YYYY-MM-DD format!");
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        // TODO add your handling code here:
        try {
            int paymentID = Integer.parseInt(txtPaymentId.getText());

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to delete this payment?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                PaymentService dao = new PaymentService();

                if (dao.deletePayment(paymentID)) {
                    JOptionPane.showMessageDialog(this, "Payment Deleted Successfully!");
                    loadPayments();
                } else {
                    JOptionPane.showMessageDialog(this, "Payment Delete Failed!");
                }
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please select a payment first!");
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        // TODO add your handling code here:
        txtPaymentId.setText("");
        txtMemberID.setText("");
        cmbPaymentMethod.setSelectedIndex(0);
        txtSessionCost.setText("");
        txtEquipmentCost.setText("");
        txtAmount.setText("");
        txtPaymentDate.setText("");
        txtPaymentDate.setText(java.time.LocalDate.now().toString());
        cmbPaymentStatus.setSelectedItem("Paid");
    }//GEN-LAST:event_btnClearActionPerformed

    private void tblPaymentsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblPaymentsMouseClicked
        // TODO add your handling code here:
        int row = tblPayments.getSelectedRow();

        if (row >= 0) {
            txtPaymentId.setText(tblPayments.getValueAt(row, 0).toString());
            txtMemberID.setText(tblPayments.getValueAt(row, 1).toString());
            cmbPaymentMethod.setSelectedItem(tblPayments.getValueAt(row, 2).toString());
            txtSessionCost.setText(tblPayments.getValueAt(row, 3).toString());
            txtEquipmentCost.setText(tblPayments.getValueAt(row, 4).toString());
            txtAmount.setText(tblPayments.getValueAt(row, 5).toString());
            txtPaymentDate.setText(tblPayments.getValueAt(row, 6).toString());
            cmbPaymentStatus.setSelectedItem(tblPayments.getValueAt(row, 7).toString());
        }
    }//GEN-LAST:event_tblPaymentsMouseClicked

    private void txtEquipmentCostActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtEquipmentCostActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEquipmentCostActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JComboBox<String> cmbPaymentMethod;
    private javax.swing.JComboBox<String> cmbPaymentStatus;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLable1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblPayments;
    private javax.swing.JTextField txtAmount;
    private javax.swing.JTextField txtEquipmentCost;
    private javax.swing.JTextField txtMemberID;
    private javax.swing.JTextField txtPaymentDate;
    private javax.swing.JTextField txtPaymentId;
    private javax.swing.JTextField txtSessionCost;
    // End of variables declaration//GEN-END:variables
}
