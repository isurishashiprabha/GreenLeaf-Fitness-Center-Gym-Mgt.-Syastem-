package model;

public class Payment {

    private int paymentID;
    private int memberID;
    private double amount;
    private String paymentDate;
    private String paymentMethod;
    private double sessionCost;
    private double equipmentCost;
    private String paymentStatus;

    public Payment(int paymentID, int memberID, double amount,
            String paymentDate, String paymentMethod,
            double sessionCost, double equipmentCost,
            String paymentStatus) {

        this.paymentID = paymentID;
        this.memberID = memberID;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.paymentMethod = paymentMethod;
        this.sessionCost = sessionCost;
        this.equipmentCost = equipmentCost;
        this.paymentStatus = paymentStatus;
    }

    public int getPaymentID() {
        return paymentID;
    }

    public int getMemberID() {
        return memberID;
    }

    public double getAmount() {
        return amount;
    }

    public String getPaymentDate() {
        return paymentDate;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public double getSessionCost() {
        return sessionCost;
    }

    public double getEquipmentCost() {
        return equipmentCost;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentID(int paymentID) {
        this.paymentID = paymentID;
    }

    public void setMemberID(int memberID) {
        this.memberID = memberID;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setPaymentDate(String paymentDate) {
        this.paymentDate = paymentDate;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void setSessionCost(double sessionCost) {
        this.sessionCost = sessionCost;
    }

    public void setEquipmentCost(double equipmentCost) {
        this.equipmentCost = equipmentCost;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public double calculateTotal() {
        return Math.round((sessionCost + equipmentCost) * 100) / 100.0;
    }

    public static double calculateTotal(double sessionCost, double equipmentCost) {
        return Math.round((sessionCost + equipmentCost) * 100) / 100.0;
    }

    public String printReceipt() {
        return "========== PAYMENT RECEIPT ==========\n"
                + "Payment ID    : " + paymentID + "\n"
                + "Member ID     : " + memberID + "\n"
                + "Payment Date  : " + paymentDate + "\n"
                + "Payment Method: " + paymentMethod + "\n"
                + "-------------------------------------\n"
                + "Session Cost  : Rs. " + sessionCost + "\n"
                + "Equipment Cost: Rs. " + equipmentCost + "\n"
                + "-------------------------------------\n"
                + "Total Amount  : Rs. " + amount + "\n"
                + "Payment Status: " + paymentStatus + "\n"
                + "=====================================\n"
                + "       Thank You!\n";
    }
}
