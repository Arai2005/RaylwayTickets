package model;

public class Passenger {

    private int id;
    private String fullName;
    private String phone;
    private String passportNumber;

    public Passenger(int id, String fullName,
                     String phone, String passportNumber) {
        this.id = id;
        this.fullName = fullName;
        this.phone = phone;
        this.passportNumber = passportNumber;
    }

    public int getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhone() {
        return phone;
    }

    public String getPassportNumber() {
        return passportNumber;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setPassportNumber(String passportNumber) {
        this.passportNumber = passportNumber;
    }

    @Override
    public String toString() {
        return id + " | " + fullName + " | "
                + phone + " | " + passportNumber;
    }
}