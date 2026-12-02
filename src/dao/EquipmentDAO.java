package dao;

import config.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;

public class EquipmentDAO {

    public DefaultTableModel getAllEquipment() {
        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("Equipment ID");
        model.addColumn("Trainer ID");
        model.addColumn("Equipment Name");
        model.addColumn("Quantity");
        model.addColumn("Category");
        model.addColumn("Purchase Date");
        model.addColumn("Maintenance Cost");

        String sql = "SELECT * FROM equipment";

        try (Connection con = DBConnection.getConnection(); PreparedStatement pst = con.prepareStatement(sql); ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("equipmentID"),
                    rs.getInt("trainerID"),
                    rs.getString("equipmentName"),
                    rs.getInt("quantity"),
                    rs.getString("category"),
                    rs.getDate("purchaseDate"),
                    rs.getDouble("maintenanceCost")
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return model;
    }

    public boolean addEquipment(int trainerID, String equipmentName,
            int quantity, String category, String purchaseDate,
            double maintenanceCost) {

        String sql = "INSERT INTO equipment "
                + "(trainerID, equipmentName, quantity, category, purchaseDate, maintenanceCost) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection(); PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, trainerID);
            pst.setString(2, equipmentName);
            pst.setInt(3, quantity);
            pst.setString(4, category);
            pst.setDate(5, java.sql.Date.valueOf(purchaseDate));
            pst.setDouble(6, maintenanceCost);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateEquipment(int equipmentID, int trainerID,
            String equipmentName, int quantity,
            String category, String purchaseDate,
            double maintenanceCost) {

        String sql = "UPDATE equipment SET trainerID=?, equipmentName=?, "
                + "quantity=?, category=?, purchaseDate=?, maintenanceCost=? "
                + "WHERE equipmentID=?";

        try (Connection con = DBConnection.getConnection(); PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, trainerID);
            pst.setString(2, equipmentName);
            pst.setInt(3, quantity);
            pst.setString(4, category);
            pst.setDate(5, java.sql.Date.valueOf(purchaseDate));
            pst.setDouble(6, maintenanceCost);
            pst.setInt(7, equipmentID);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteEquipment(int equipmentID) {

        String sql = "DELETE FROM equipment WHERE equipmentID=?";

        try (Connection con = DBConnection.getConnection(); PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, equipmentID);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
