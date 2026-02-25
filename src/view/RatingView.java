
package view;

import model.Rating;

public class RatingView {
     public void displayRatingInfo(Rating rating) {
        System.out.println("Rating ID: " + rating.getRatingID());
        System.out.println("Grade: " + rating.getGrade());
        System.out.println("Feedback: " + rating.getFeedback());
    }

    public void showNotification(String msg) {
        System.out.println("Notification: " + msg);
    }
}
