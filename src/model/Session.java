package model;

public class Session {
    private int sessionID;
    private int memberID;
    private int trainerID;
    private String sessionType;
    private String sessionDate;

    public Session() {
    }

    public Session(int sessionID, int memberID,
                   int trainerID, String sessionType,
                   String sessionDate) {

        this.sessionID = sessionID;
        this.memberID = memberID;
        this.trainerID = trainerID;
        this.sessionType = sessionType;
        this.sessionDate = sessionDate;
    }

    public int getSessionID() {
        return sessionID;
    }

    public void setSessionID(int sessionID) {
        this.sessionID = sessionID;
    }

    public int getMemberID() {
        return memberID;
    }

    public void setMemberID(int memberID) {
        this.memberID = memberID;
    }

    public int getTrainerID() {
        return trainerID;
    }

    public void setTrainerID(int trainerID) {
        this.trainerID = trainerID;
    }

    public String getSessionType() {
        return sessionType;
    }

    public void setSessionType(String sessionType) {
        this.sessionType = sessionType;
    }

    public String getSessionDate() {
        return sessionDate;
    }

    public void setSessionDate(String sessionDate) {
        this.sessionDate = sessionDate;
    }
}
