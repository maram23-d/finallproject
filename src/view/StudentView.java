
package view;

import model.Student;

public class StudentView {
    public void displayStudentInfo(Student student) {
        System.out.println("Student ID: " + student.getID());
        System.out.println("Name: " + student.getName());
        System.out.println("Email: " + student.getEmail());
        System.out.println("Major: " + student.getMajor());
    }

    public void showNotification(String msg) {
        System.out.println("Notification: " + msg);
    }
}
