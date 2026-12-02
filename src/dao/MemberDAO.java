package dao;

import config.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;

public class MemberDAO {

    public DefaultTableModel getAllMembers() {

        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("Member ID");
        model.addColumn("Name");
        model.addColumn("Age");
        model.addColumn("Gender");
        model.addColumn("Contact");
        model.addColumn("Membership Type");
        model.addColumn("Join Date");
        model.addColumn("Trainer ID");

        String sql = "SELECT * FROM members";

        try (Connection con = DBConnection.getConnection(); PreparedStatement pst = con.prepareStatement(sql); ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("memberID"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("gender"),
                    rs.getString("contactNumber"),
                    rs.getString("membershipType"),
                    rs.getString("joinDate"),
                    rs.getInt("trainerID")
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return model;
    }

    public boolean addMember(
            String name,
            int age,
            String gender,
            String contactNumber,
            String membershipType,
            String joinDate,
            int trainerID) {

        String sql = "INSERT INTO members "
                + "(name, age, gender, contactNumber, membershipType, joinDate, trainerID) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection(); PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, name);
            pst.setInt(2, age);
            pst.setString(3, gender);
            pst.setString(4, contactNumber);
            pst.setString(5, membershipType);
            pst.setString(6, joinDate);
            pst.setInt(7, trainerID);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateMember(
            int memberID,
            String name,
            int age,
            String gender,
            String contactNumber,
            String membershipType,
            String joinDate,
            int trainerID) {

        String sql = "UPDATE members SET name=?, age=?, gender=?, "
                + "contactNumber=?, membershipType=?, joinDate=?, trainerID=? "
                + "WHERE memberID=?";

        try (Connection con = DBConnection.getConnection(); PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, name);
            pst.setInt(2, age);
            pst.setString(3, gender);
            pst.setString(4, contactNumber);
            pst.setString(5, membershipType);
            pst.setString(6, joinDate);
            pst.setInt(7, trainerID);
            pst.setInt(8, memberID);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteMember(int memberID) {

        String sql = "DELETE FROM members WHERE memberID=?";

        try (Connection con = DBConnection.getConnection(); PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, memberID);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
