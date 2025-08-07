package app.people.users;

import app.people.Person;
import app.reviews.Review;
import app.shows.Show;

public interface NormalUser extends Person {
    /**
     * @return the number of app.shows.reviews written by the user
     */
    int getReviewsNum();

    /**
     * Adds a review to the reviews of the user
     *
     * @param review the review to be added
     */
    void addReview(Review review);

    /**
     * Checks if the user has already reviewed a show
     *
     * @param show the show to be checked
     * @return true if the user has already reviewed the show, false otherwise
     */
    boolean alreadyReviewed(Show show);
}
