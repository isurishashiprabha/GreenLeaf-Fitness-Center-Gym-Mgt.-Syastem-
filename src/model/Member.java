package model;

public class Member extends Person {

    private int memberID;
    private int age;
    private String gender;
    private String membershipType;
    private String joinDate;
    private int trainerID;

    public Member() {
    }

    public Member(int memberID, String name, int age,
            String gender, String contactNumber,
            String membershipType, String joinDate,
            int trainerID) {

        super(name, contactNumber);

        this.memberID = memberID;
        this.age = age;
        this.gender = gender;
        this.membershipType = membershipType;
        this.joinDate = joinDate;
        this.trainerID = trainerID;
    }

    public int getMemberID() {
        return memberID;
    }

    public void setMemberID(int memberID) {
        this.memberID = memberID;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getMembershipType() {
        return membershipType;
    }

    public void setMembershipType(String membershipType) {
        this.membershipType = membershipType;
    }

    public String getJoinDate() {
        return joinDate;
    }

    public void setJoinDate(String joinDate) {
        this.joinDate = joinDate;
    }

    public int getTrainerID() {
        return trainerID;
    }

    public void setTrainerID(int trainerID) {
        this.trainerID = trainerID;
    }

    @Override
    public String getRole() {
        return "Member";
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | " + membershipType + ", age " + age;
    }
}
