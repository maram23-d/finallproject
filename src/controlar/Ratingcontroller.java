
package controlar;

import model.Rating;
import view.RatingView;

public class Ratingcontroller {
    private Rating rating;
    private RatingView view;

    // Constructor
    public Ratingcontroller(Rating r, RatingView v) {
        this.rating = r;
        this.view = v;
    }

    // تسجيل تقييم
    public void addRating() {
        view.showNotification("Rating Added Successfully");
    }

    // عرض التقييم
    public void viewRating() {
        view.displayRatingInfo(rating);
    }
}
