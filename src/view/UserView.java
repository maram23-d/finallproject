
package view;

import model.User;
public class UserView {
     public void displayUserInfo(User user) {
        System.out.println("User ID: " + user.getID());
        System.out.println("Name: " + user.getName());
        System.out.println("Email: " + user.getEmail());
    }

    public void showNotification(String msg) {
        System.out.println("Notification: " + msg);
    }
}
