
package controlar;

import model.Project;
import view.ProjectView;

public class Projectcontrolar {
     private Project project;
    private ProjectView view;

    // Constructor
    public Projectcontrolar(Project p, ProjectView v) {
        this.project = p;
        this.view = v;
    }

    // تسجيل مشروع
    public void registerProject() {
        view.showNotification("Project Registered Successfully");
    }

    // عرض المشروع
    public void viewProject() {
        view.displayProjectInfo(project);
    }
}
