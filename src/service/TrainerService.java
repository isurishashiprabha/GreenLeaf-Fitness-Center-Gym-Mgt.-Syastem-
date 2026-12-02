package service;
import dao.TrainerDAO;
import javax.swing.table.DefaultTableModel;
import util.ValidationUtil;

public class TrainerService {

    private final TrainerDAO trainerDAO = new TrainerDAO();

    public DefaultTableModel getAllTrainers() {
        return trainerDAO.getAllTrainers();
    }

    public boolean addTrainer(String name, String contactNumber,
            String specialization, double sessionFee) {
        validateTrainer(name, contactNumber, specialization, sessionFee);
        return trainerDAO.addTrainer(name.trim(), contactNumber.trim(),
                specialization.trim(), sessionFee);
    }

    public boolean updateTrainer(int trainerID, String name,
            String contactNumber, String specialization, double sessionFee) {
        ValidationUtil.requirePositive(trainerID, "Trainer ID");
        validateTrainer(name, contactNumber, specialization, sessionFee);
        return trainerDAO.updateTrainer(trainerID, name.trim(), contactNumber.trim(),
                specialization.trim(), sessionFee);
    }

    public boolean deleteTrainer(int trainerID) {
        ValidationUtil.requirePositive(trainerID, "Trainer ID");
        return trainerDAO.deleteTrainer(trainerID);
    }

    private void validateTrainer(String name, String contactNumber,
            String specialization, double sessionFee) {
        ValidationUtil.requireText(name, "Trainer name");
        ValidationUtil.requireText(contactNumber, "Contact number");
        ValidationUtil.requireText(specialization, "Specialization");
        ValidationUtil.requireNonNegative(sessionFee, "Session fee");
    }
}
