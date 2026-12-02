package model;

import javax.swing.table.DefaultTableModel;

public class Receptionist extends Person {

    private int employeeID;
    private String username;
    private String password;

    public Receptionist() {
    }

    public Receptionist(int employeeID, String name,
                        String username, String password) {
        super(name, "");
        this.employeeID = employeeID;
        this.username = username;
        this.password = password;
    }

    public int getEmployeeID() { return employeeID; }
    public void setEmployeeID(int employeeID) { this.employeeID = employeeID; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    @Override
    public String getRole() {
        return "Receptionist";
    }

    public boolean login() throws java.sql.SQLException {
        return new service.AuthenticationService()
                .login(username, password) != null;
    }

    public boolean registerMember(String name, int age, String gender,
            String contact, String type, String joinDate, int trainerID) {
        return new service.MemberService().addMember(
                name, age, gender, contact, type, joinDate, trainerID);
    }

    public DefaultTableModel searchMember(String keyword) {
        DefaultTableModel all = new service.MemberService().getAllMembers();
        DefaultTableModel result = new DefaultTableModel();
        for (int c = 0; c < all.getColumnCount(); c++) {
            result.addColumn(all.getColumnName(c));
        }
        String k = keyword == null ? "" : keyword.trim().toLowerCase();
        for (int r = 0; r < all.getRowCount(); r++) {
            for (int c = 0; c < all.getColumnCount(); c++) {
                Object v = all.getValueAt(r, c);
                if (v != null && v.toString().toLowerCase().contains(k)) {
                    Object[] row = new Object[all.getColumnCount()];
                    for (int i = 0; i < row.length; i++) {
                        row[i] = all.getValueAt(r, i);
                    }
                    result.addRow(row);
                    break;
                }
            }
        }
        return result;
    }
}