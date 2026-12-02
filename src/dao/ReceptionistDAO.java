package dao;

import config.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ReceptionistDAO {

    public String authenticate(String username, String password)
            throws SQLException {

        String sql = "SELECT name FROM receptionists "
                   + "WHERE username = ? AND password = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getString("name");
                }
            }
        }

        return null;
    }

    public String findName(String username) throws SQLException {

        String sql = "SELECT name FROM receptionists WHERE username = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("name");
                }
            }
        }

        return null;
    }

    public boolean updateName(String username, String newName)
            throws SQLException {

        String sql = "UPDATE receptionists SET name = ? WHERE username = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newName);
            ps.setString(2, username);

            return ps.executeUpdate() > 0;
        }
    }

    public boolean updatePassword(String username, String newPassword)
            throws SQLException {

        String sql = "UPDATE receptionists SET password = ? WHERE username = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newPassword);
            ps.setString(2, username);

            return ps.executeUpdate() > 0;
        }
    }
}
