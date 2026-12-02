package model;

public class Trainer extends Person {
    private int trainerID;
    private String specialization;
    private double sessionFee;

    public Trainer() {
    }

    public Trainer(int trainerID, String trainerName,
                    String specialization, String contactNumber,
                    double sessionFee) {

        super(trainerName, contactNumber);

        this.trainerID = trainerID;
        this.specialization = specialization;
        this.sessionFee = sessionFee;
    }

    public int getTrainerID() {
        return trainerID;
    }

    public void setTrainerID(int trainerID) {
        this.trainerID = trainerID;
    }

    public String getTrainerName() {
        return name;
    }

    public void setTrainerName(String trainerName) {
        this.name = trainerName;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public double getSessionFee() {
        return sessionFee;
    }

    public void setSessionFee(double sessionFee) {
        this.sessionFee = sessionFee;
    }

    @Override
    public String getRole() {
        return "Trainer";
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | " + specialization
                + ", Rs. " + sessionFee + " per session";
    }
}
