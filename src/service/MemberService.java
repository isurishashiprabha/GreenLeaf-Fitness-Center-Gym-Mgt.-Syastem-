package service;
import dao.MemberDAO;
import javax.swing.table.DefaultTableModel;
import util.ValidationUtil;

public class MemberService {

    private final MemberDAO memberDAO = new MemberDAO();

    public DefaultTableModel getAllMembers() {
        return memberDAO.getAllMembers();
    }

    public boolean addMember(String name, int age, String gender,
            String contactNumber, String membershipType, String joinDate,
            int trainerID) {
        validateMember(name, age, gender, contactNumber, membershipType, joinDate, trainerID);
        return memberDAO.addMember(name.trim(), age, gender.trim(),
                contactNumber.trim(), membershipType.trim(), joinDate.trim(), trainerID);
    }

    public boolean updateMember(int memberID, String name, int age, String gender,
            String contactNumber, String membershipType, String joinDate,
            int trainerID) {
        ValidationUtil.requirePositive(memberID, "Member ID");
        validateMember(name, age, gender, contactNumber, membershipType, joinDate, trainerID);
        return memberDAO.updateMember(memberID, name.trim(), age, gender.trim(),
                contactNumber.trim(), membershipType.trim(), joinDate.trim(), trainerID);
    }

    public boolean deleteMember(int memberID) {
        ValidationUtil.requirePositive(memberID, "Member ID");
        return memberDAO.deleteMember(memberID);
    }

    private void validateMember(String name, int age, String gender,
            String contactNumber, String membershipType, String joinDate,
            int trainerID) {
        ValidationUtil.requireText(name, "Member name");
        ValidationUtil.requireRange(age, 1, 120, "Age");
        ValidationUtil.requireText(gender, "Gender");
        ValidationUtil.requireText(contactNumber, "Contact number");
        ValidationUtil.requireText(membershipType, "Membership type");
        ValidationUtil.requireText(joinDate, "Join date");
        ValidationUtil.requirePositive(trainerID, "Trainer ID");
    }
}
