
package view;

import model.Professor;

public class PrafessorView {
    public void displayProfessorInfo(Professor professor) {
        System.out.println("Professor ID: " + professor.getID());
        System.out.println("Name: " + professor.getName());
        System.out.println("Email: " + professor.getEmail());
        System.out.println("Department: " + professor.getDepartment());
    }

    public void showNotification(String msg) {
        System.out.println("Notification: " + msg);
    }
}
