package service;
import dao.SessionDAO;
import javax.swing.table.DefaultTableModel;
import util.ValidationUtil;

public class SessionService {

    private final SessionDAO sessionDAO = new SessionDAO();

    public DefaultTableModel getAllSessions() {
        return sessionDAO.getAllSessions();
    }

    public boolean addSession(int memberID, int trainerID,
            String sessionType, String sessionDate) {
        validateSession(memberID, trainerID, sessionType, sessionDate);
        return sessionDAO.addSession(memberID, trainerID,
                sessionType.trim(), sessionDate.trim());
    }

    public boolean updateSession(int sessionID, int memberID, int trainerID,
            String sessionType, String sessionDate) {
        ValidationUtil.requirePositive(sessionID, "Session ID");
        validateSession(memberID, trainerID, sessionType, sessionDate);
        return sessionDAO.updateSession(sessionID, memberID, trainerID,
                sessionType.trim(), sessionDate.trim());
    }

    public boolean deleteSession(int sessionID) {
        ValidationUtil.requirePositive(sessionID, "Session ID");
        return sessionDAO.deleteSession(sessionID);
    }

    private void validateSession(int memberID, int trainerID,
            String sessionType, String sessionDate) {
        ValidationUtil.requirePositive(memberID, "Member ID");
        ValidationUtil.requirePositive(trainerID, "Trainer ID");
        ValidationUtil.requireText(sessionType, "Session type");
        ValidationUtil.requireText(sessionDate, "Session date");
    }
}
