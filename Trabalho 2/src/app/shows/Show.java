package app.shows;

import app.people.artists.Artist;
import app.reviews.Review;
import app.shows.genres.Genre;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

public interface Show {
    /**
     * get the title of the show
     *
     * @return the title of the show
     */
    String getTitle();

    /**
     * get the year of release of the show
     *
     * @return the year of release of the show
     */
    int getYearOfRelease();

    /**
     * get the genres of the show
     *
     * @return A set of genres of the show
     */
    Set<Genre> getGenres();

    /**
     * get the actors of the show
     *
     * @return An ArrayList of actors of the show
     */
    List<Artist> getActors();

    /**
     * get the producer of the show
     *
     * @return the producer of the show
     */
    Artist getProducer();

    /**
     * get the main genre of the show
     *
     * @return the main genre of the show
     */
    Genre getMainGenre();

    /**
     * get the minimum age to watch the show
     *
     * @return the minimum age to watch the show
     */
    String getMinAge();

    /**
     * get an iterator of the artists of the show
     *
     * @return an iterator of the artists of the show
     */
    Iterator<Artist> getArtistsIterator();

    /**
     * adds a review to the show
     *
     * @param review the review to be added
     */
    void addReview(Review review);

    /**
     * get the number of reviews of the show
     *
     * @return the number of reviews of the show
     */
    int getNumReviews();

    /**
     * get an iterator of the reviews of the show
     *
     * @return an iterator of the reviews of the show
     */
    Iterator<Review> getReviewsIterator();

    /**
     * get the mean rating of the show
     *
     * @return the mean rating of the show
     */
    double getMeanRating();

    /**
     * get the artists of the show
     *
     * @return the artists of the show
     */
    Set<Artist> getArtists();
}
