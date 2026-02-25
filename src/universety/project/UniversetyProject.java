
package universety.project;
import model.Project;
import model.Rating;
import model.Comment;

import view.ProjectView;
import view.RatingView;
import view.CommentView;

import controlar.Projectcontrolar;
import controlar.Ratingcontroller;
import controlar.Commentcontroller;

import java.util.Date;
public class UniversetyProject {
    
    public static void main(String[] args) {
         Project project = new Project(1, "Multimedia System", 
                "Student Project Platform", 
                "project.pdf", 
                new Date());

        Rating rating = new Rating(1, 95, "Excellent Work");
        Comment comment = new Comment(1, "Great project!", new Date());

        // إنشاء فيو
        ProjectView projectView = new ProjectView();
        RatingView ratingView = new RatingView();
        CommentView commentView = new CommentView();

        // إنشاء كونترولر
        Projectcontrolar projectController = new Projectcontrolar(project, projectView);
        Ratingcontroller ratingController = new Ratingcontroller(rating, ratingView);
        Commentcontroller commentController = new Commentcontroller(comment, commentView);

        // تنفيذ العمليات
        projectController.registerProject();
        projectController.viewProject();

        ratingController.addRating();
        ratingController.viewRating();

        commentController.addComment();
        commentController.viewComment();
    }
    }


