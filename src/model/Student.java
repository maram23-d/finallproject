
package model;


public class Student extends User {
    private String major;

    public Student(int ID, String name, String email, String password, String major) {
        super(ID, name, email, password);
        this.major = major;
    }

    public String getMajor() { return major; }
}
