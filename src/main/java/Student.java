public class Student {

    private int id;
    private String fullName;
    private String phone;
    private String passportNumber;

    public Student(int id, String fullName,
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
}
