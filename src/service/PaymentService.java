package service;

import config.DBConnection;
import java.awt.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import model.Payment;
import dao.PaymentDAO;
import javax.swing.table.DefaultTableModel;
import util.ValidationUtil;

public class PaymentService {

    private final PaymentDAO paymentDAO = new PaymentDAO();

    public int getLastPaymentID() {
    String sql = "SELECT COALESCE(MAX(paymentID),0) FROM payments";
    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {
        return rs.next() ? rs.getInt(1) : 0;
    } catch (SQLException e) {
        e.printStackTrace();
        return 0;
    }
}
    
    public DefaultTableModel getAllPayments() {
        return paymentDAO.getAllPayments();
    }

    public boolean addPayment(int memberID, String paymentMethod,
            double sessionCost, double equipmentCost,
            double amount, String paymentDate, String paymentStatus) {
        validatePayment(memberID, paymentMethod, sessionCost, equipmentCost,
                paymentDate, paymentStatus);
        return paymentDAO.addPayment(memberID, paymentMethod.trim(), sessionCost,
                equipmentCost, amount, paymentDate.trim(), paymentStatus.trim());
    }

    public boolean updatePayment(int paymentID, int memberID,
            String paymentMethod, double sessionCost,
            double equipmentCost, double amount,
            String paymentDate, String paymentStatus) {
        ValidationUtil.requirePositive(paymentID, "Payment ID");
        validatePayment(memberID, paymentMethod, sessionCost, equipmentCost,
                paymentDate, paymentStatus);
        return paymentDAO.updatePayment(paymentID, memberID, paymentMethod.trim(),
                sessionCost, equipmentCost, amount,
                paymentDate.trim(), paymentStatus.trim());
    }

    public boolean deletePayment(int paymentID) {
        ValidationUtil.requirePositive(paymentID, "Payment ID");
        return paymentDAO.deletePayment(paymentID);
    }

    private void validatePayment(int memberID, String paymentMethod,
            double sessionCost, double equipmentCost,
            String paymentDate, String paymentStatus) {
        ValidationUtil.requirePositive(memberID, "Member ID");
        ValidationUtil.requireText(paymentMethod, "Payment method");
        ValidationUtil.requireNonNegative(sessionCost, "Session cost");
        ValidationUtil.requireNonNegative(equipmentCost, "Equipment cost");
        ValidationUtil.requireIsoDate(paymentDate, "Payment date");
        ValidationUtil.requireText(paymentStatus, "Payment status");
    }

        public double calculateSessionCost(int memberID) throws SQLException {
        String sql = "SELECT COALESCE(SUM(t.sessionFee),0) FROM sessions s "
                + "JOIN trainers t ON s.trainerID = t.trainerID WHERE s.memberID = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, memberID);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getDouble(1) : 0;
            }
        }
    }

    public double calculateDueSessionCost(int memberID) throws SQLException {
        double total = calculateSessionCost(memberID);

        String sql = "SELECT COALESCE(SUM(sessionCost),0) FROM payments "
                   + "WHERE memberID = ? AND paymentStatus = 'Paid'";
        double paid = 0;
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, memberID);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    paid = rs.getDouble(1);
                }
            }
        }
        return Math.max(0, total - paid);
    }

    public void showReceipt(java.awt.Component parent, Payment p) {
        JTextArea area = new JTextArea(p.printReceipt());
        area.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        area.setEditable(false);
        Object[] opts = {"Print", "Close"};
        int c = JOptionPane.showOptionDialog(parent, new JScrollPane(area), "Receipt",
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, opts, opts[1]);
        if (c == 0) {
            try {
                area.print();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(parent, "Printing failed: " + e.getMessage());
            }
        }
    }
}
