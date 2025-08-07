package app.reviews;

import app.people.Person;
import app.shows.Show;

public interface Review {
    /**
     * @return the comment of the review
     */
    String getComment();

    /**
     * @return the rating of the review
     */
    Rating getRating();

    /**
     * @return the author of the review
     */
    Person getAuthor();

    /**
     * @return the show that the review is about
     */
    Show getShow();
}
