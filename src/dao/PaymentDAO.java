
package dao;

import config.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;

public class PaymentDAO {

    public DefaultTableModel getAllPayments() {
        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("Payment ID");
        model.addColumn("Member ID");
        model.addColumn("Payment Method");
        model.addColumn("Session Cost");
        model.addColumn("Equipment Cost");
        model.addColumn("Amount");
        model.addColumn("Payment Date");
        model.addColumn("Payment Status");

        String sql = "SELECT * FROM payments";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("paymentID"),
                    rs.getInt("memberID"),
                    rs.getString("paymentMethod"),
                    rs.getDouble("sessionCost"),
                    rs.getDouble("equipmentCost"),
                    rs.getDouble("amount"),
                    rs.getDate("paymentDate"),
                    rs.getString("paymentStatus")
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return model;
    }
    
public boolean addPayment(int memberID, String paymentMethod,
        double sessionCost, double equipmentCost,
        double amount, String paymentDate, String paymentStatus) {

    String sql = "INSERT INTO payments "
            + "(memberID, paymentMethod, sessionCost, equipmentCost, "
            + "amount, paymentDate, paymentStatus) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?)";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql)) {

        pst.setInt(1, memberID);
        pst.setString(2, paymentMethod);
        pst.setDouble(3, sessionCost);
        pst.setDouble(4, equipmentCost);
        pst.setDouble(5, amount);
        pst.setDate(6, java.sql.Date.valueOf(paymentDate));
        pst.setString(7, paymentStatus);

        return pst.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

public boolean updatePayment(int paymentID, int memberID,
        String paymentMethod, double sessionCost,
        double equipmentCost, double amount,
        String paymentDate, String paymentStatus) {

    String sql = "UPDATE payments SET memberID=?, paymentMethod=?, "
            + "sessionCost=?, equipmentCost=?, amount=?, "
            + "paymentDate=?, paymentStatus=? WHERE paymentID=?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql)) {

        pst.setInt(1, memberID);
        pst.setString(2, paymentMethod);
        pst.setDouble(3, sessionCost);
        pst.setDouble(4, equipmentCost);
        pst.setDouble(5, amount);
        pst.setDate(6, java.sql.Date.valueOf(paymentDate));
        pst.setString(7, paymentStatus);
        pst.setInt(8, paymentID);

        return pst.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

public boolean deletePayment(int paymentID) {

    String sql = "DELETE FROM payments WHERE paymentID=?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql)) {

        pst.setInt(1, paymentID);

        return pst.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

}
