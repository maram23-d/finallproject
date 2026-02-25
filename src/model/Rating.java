
package model;


public class Rating {
    private int ratingID;
    private double grade;
    private String feedback;

    // Constructor واحد لإنشاء Rating
    public Rating(int ratingID, double grade, String feedback) {
        this.ratingID = ratingID;
        this.grade = grade;
        this.feedback = feedback;
    }

    // getters لكل خاصية
    public int getRatingID() {
        return ratingID;
    }

    public double getGrade() {
        return grade;
    }

    public String getFeedback() {
        return feedback;
    }
}
