
package view;

    import model.Admin;

public class AdminView {
    
    public void displayAdminInfo(Admin admin) {
        System.out.println("Admin ID: " + admin.getID());
        System.out.println("Name: " + admin.getName());
        System.out.println("Email: " + admin.getEmail());
    }

    public void showNotification(String msg) {
        System.out.println("Notification: " + msg);
    }
}
