
package model;

public class Professor extends User {
    private String department;

    public Professor(int ID, String name, String email, String password, String department) {
        super(ID, name, email, password);
        this.department = department;
    }

    public String getDepartment() { return department; }
}
