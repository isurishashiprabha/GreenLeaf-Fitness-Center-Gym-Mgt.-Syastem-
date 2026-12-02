package service;

import dao.ReceptionistDAO;
import java.sql.SQLException;

public class AuthenticationService {

    private final ReceptionistDAO receptionistDAO =
            new ReceptionistDAO();

    public String login(String username, String password)
            throws SQLException {

        if (username == null || username.trim().isEmpty()) {
            return null;
        }

        if (password == null || password.isEmpty()) {
            return null;
        }

        return receptionistDAO.authenticate(
                username.trim(), password
        );
    }

    public static final String ADMIN_USERNAME = "admin";

    public boolean isAdmin(String username) {
        return username != null
                && ADMIN_USERNAME.equalsIgnoreCase(username.trim());
    }

    public String getProfileName(String username) throws SQLException {
        return receptionistDAO.findName(username);
    }

    public void updateProfileName(String username, String newName)
            throws SQLException {

        util.ValidationUtil.requireText(newName, "Name");

        if (newName.trim().length() > 100) {
            throw new IllegalArgumentException(
                    "Name must be 100 characters or fewer.");
        }

        if (!receptionistDAO.updateName(username, newName.trim())) {
            throw new IllegalArgumentException("Profile could not be found.");
        }
    }

    public void changePassword(String username, String currentPassword,
            String newPassword) throws SQLException {

        if (currentPassword == null || currentPassword.isEmpty()) {
            throw new IllegalArgumentException(
                    "Enter your current password to change it.");
        }

        if (receptionistDAO.authenticate(username, currentPassword) == null) {
            throw new IllegalArgumentException(
                    "Current password is incorrect.");
        }

        if (newPassword == null || newPassword.length() < 4) {
            throw new IllegalArgumentException(
                    "New password must be at least 4 characters.");
        }

        if (!receptionistDAO.updatePassword(username, newPassword)) {
            throw new IllegalArgumentException("Profile could not be found.");
        }
    }
}
