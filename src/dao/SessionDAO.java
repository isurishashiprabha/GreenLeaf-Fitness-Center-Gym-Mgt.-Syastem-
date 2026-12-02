package dao;

import config.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;

public class SessionDAO {

    public DefaultTableModel getAllSessions() {

        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("Session ID");
        model.addColumn("Member ID");
        model.addColumn("Trainer ID");
        model.addColumn("Session Type");
        model.addColumn("Session Date");

        String sql = "SELECT * FROM sessions";

        try (Connection con = DBConnection.getConnection(); PreparedStatement pst = con.prepareStatement(sql); ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("sessionID"),
                    rs.getInt("memberID"),
                    rs.getInt("trainerID"),
                    rs.getString("sessionType"),
                    rs.getString("sessionDate")
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return model;
    }

    public boolean addSession(int memberID, int trainerID,
            String sessionType, String sessionDate) {

        String sql = "INSERT INTO sessions "
                + "(memberID, trainerID, sessionType, sessionDate) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection(); PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, memberID);
            pst.setInt(2, trainerID);
            pst.setString(3, sessionType);
            pst.setString(4, sessionDate);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public boolean updateSession(int sessionID, int memberID,
        int trainerID, String sessionType, String sessionDate) {

    String sql = "UPDATE sessions SET memberID=?, trainerID=?, "
            + "sessionType=?, sessionDate=? WHERE sessionID=?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql)) {

        pst.setInt(1, memberID);
        pst.setInt(2, trainerID);
        pst.setString(3, sessionType);
        pst.setString(4, sessionDate);
        pst.setInt(5, sessionID);

        return pst.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
  public boolean deleteSession(int sessionID) {
      String sql = "DELETE FROM sessions WHERE sessionID=?";
      
      try (Connection con = DBConnection.getConnection();
              PreparedStatement pst = con.prepareStatement(sql)) {
          pst.setInt(1, sessionID);
          return pst.executeUpdate() > 0;
      } catch (SQLException e) {
          e.printStackTrace();
          return false;
      }
  }  
}
