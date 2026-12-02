package model;

public abstract class Person {

    protected String name;
    protected String contactNumber;

    public Person() {
    }

    public Person(String name, String contactNumber) {
        this.name = name;
        this.contactNumber = contactNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public abstract String getRole();

    public String getDetails() {
        return getRole() + ": " + name + " (" + contactNumber + ")";
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }
}
