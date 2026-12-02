package model;

public class Equipment {
    private int equipmentID;
    private int trainerID;
    private String equipmentName;
    private int quantity;
    private String category;
    private String purchaseDate;
    private int maintaincost;

    public Equipment() {
    }
    public Equipment(int equipmentID, int trainerID,
                     String equipmentName, int quantity,
                     String category, String purchaseDate, int maintaincost) {

        this.equipmentID = equipmentID;
        this.trainerID = trainerID;
        this.equipmentName = equipmentName;
        this.quantity = quantity;
        this.category = category;
        this.purchaseDate = purchaseDate;
        this.maintaincost = maintaincost;
    }

    public int getEquipmentID() {
        return equipmentID;
    }

    public void setEquipmentID(int equipmentID) {
        this.equipmentID = equipmentID;
    }

    public int getTrainerID() {
        return trainerID;
    }

    public void setTrainerID(int trainerID) {
        this.trainerID = trainerID;
    }

    public String getEquipmentName() {
        return equipmentName;
    }

    public void setEquipmentName(String equipmentName) {
        this.equipmentName = equipmentName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(String purchaseDate) {
        this.purchaseDate = purchaseDate;
    }
    
    public void setMaintaincost( int maintaincost) {
        this.maintaincost = maintaincost;
    }
}
