package app.people.users;

import app.people.Person;
import app.reviews.Review;
import app.shows.Show;

public interface NormalUser extends Person {
    /**
     * @return the number of app.shows.reviews written by the user
     */
    int getReviewsNum();

    void addReview(Review review);

    boolean alreadyReviewed(Show show);
}
