
package view;

import model.Project;
public class ProjectView {
     public void displayProjectInfo(Project project) {
        System.out.println("Project ID: " + project.getProjectID());
        System.out.println("Title: " + project.getTitle());
        System.out.println("Description: " + project.getDescription());
        System.out.println("File Path: " + project.getFilePath());
        System.out.println("Upload Date: " + project.getUploadDate());
    }

    public void showNotification(String msg) {
        System.out.println("Notification: " + msg);
    }
}
