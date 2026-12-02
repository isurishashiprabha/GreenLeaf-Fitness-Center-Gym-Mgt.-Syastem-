package service;

import dao.EquipmentDAO;
import javax.swing.table.DefaultTableModel;
import util.ValidationUtil;

public class EquipmentService {

    private final EquipmentDAO equipmentDAO = new EquipmentDAO();

    public DefaultTableModel getAllEquipment() {
        return equipmentDAO.getAllEquipment();
    }

    public boolean addEquipment(int trainerID, String equipmentName,
            int quantity, String category, String purchaseDate,
            double maintenanceCost) {
        validateEquipment(trainerID, equipmentName, quantity, category,
                purchaseDate, maintenanceCost);
        return equipmentDAO.addEquipment(trainerID, equipmentName.trim(),
                quantity, category.trim(), purchaseDate.trim(), maintenanceCost);
    }

    public boolean updateEquipment(int equipmentID, int trainerID,
            String equipmentName, int quantity, String category,
            String purchaseDate, double maintenanceCost) {
        ValidationUtil.requirePositive(equipmentID, "Equipment ID");
        validateEquipment(trainerID, equipmentName, quantity, category,
                purchaseDate, maintenanceCost);
        return equipmentDAO.updateEquipment(equipmentID, trainerID,
                equipmentName.trim(), quantity, category.trim(),
                purchaseDate.trim(), maintenanceCost);
    }

    public boolean deleteEquipment(int equipmentID) {
        ValidationUtil.requirePositive(equipmentID, "Equipment ID");
        return equipmentDAO.deleteEquipment(equipmentID);
    }

    private void validateEquipment(int trainerID, String equipmentName,
            int quantity, String category, String purchaseDate,
            double maintenanceCost) {
        ValidationUtil.requirePositive(trainerID, "Trainer ID");
        ValidationUtil.requireText(equipmentName, "Equipment name");
        ValidationUtil.requireRange(quantity, 1, Integer.MAX_VALUE, "Quantity");
        ValidationUtil.requireText(category, "Category");
        ValidationUtil.requireIsoDate(purchaseDate, "Purchase date");
        ValidationUtil.requireNonNegative(maintenanceCost, "Maintenance cost");
    }
}
