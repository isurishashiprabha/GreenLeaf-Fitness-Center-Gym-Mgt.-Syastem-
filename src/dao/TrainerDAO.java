/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import config.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;

public class TrainerDAO {

    private static String nameColumn;

    /**
     * The trainers table may call this column "name" or "trainerName".
     * Look at the real table once and use whichever exists.
     */
    public static synchronized String nameColumn() {
        if (nameColumn == null) {
            nameColumn = "name";
            try (Connection con = DBConnection.getConnection();
                    ResultSet rs = con.getMetaData().getColumns(con.getCatalog(), null, "trainers", null)) {
                while (rs.next()) {
                    String col = rs.getString("COLUMN_NAME");
                    if (col.equalsIgnoreCase("trainerName")) {
                        nameColumn = col;
                        break;
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
                nameColumn = null;   // try again next time
                return "name";
            }
        }
        return nameColumn;
    }

    public DefaultTableModel getAllTrainers() {

        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("Trainer ID");
        model.addColumn("Trainer Name");
        model.addColumn("Contact Number");
        model.addColumn("Specialization");
        model.addColumn("Session Fee");

        String sql = "SELECT * FROM trainers";

        try (Connection con = DBConnection.getConnection(); PreparedStatement pst = con.prepareStatement(sql); ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("trainerID"),
                    rs.getString(nameColumn()),
                    rs.getString("contactNumber"),
                    rs.getString("specialization"),
                    rs.getDouble("sessionFee")
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return model;
    }

    public boolean addTrainer(
            String name,
            String contactNumber,
            String specialization,
            double sessionFee) {

        String sql = "INSERT INTO trainers "
                + "(" + nameColumn() + ", contactNumber, specialization, sessionFee) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection(); PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, name);
            pst.setString(2, contactNumber);
            pst.setString(3, specialization);
            pst.setDouble(4, sessionFee);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateTrainer(int trainerID, String name,
            String contactNumber, String specialization, double sessionFee) {

        String sql = "UPDATE trainers SET " + nameColumn() + "=?, contactNumber=?, "
                + "specialization=?, sessionFee=? WHERE trainerID=?";

        try (Connection con = DBConnection.getConnection(); PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, name);
            pst.setString(2, contactNumber);
            pst.setString(3, specialization);
            pst.setDouble(4, sessionFee);
            pst.setInt(5, trainerID);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteTrainer(int trainerID) {

        String sql = "DELETE FROM trainers WHERE trainerID=?";

        try (Connection con = DBConnection.getConnection(); PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, trainerID);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
