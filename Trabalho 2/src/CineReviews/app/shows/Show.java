package app.shows;

import app.people.artists.Artist;
import app.reviews.Review;
import app.shows.genres.Genre;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

public interface Show {
    String getTitle();

    int getYearOfRelease();

    Set<Genre> getGenres();

    ArrayList<Artist> getActors();

    Artist getProducer();

    Genre getMainGenre();

    String getMinAge();

    Iterator<Artist> getArtistsIterator();

    void addReview(Review review);

    int getNumReviews();

    Iterator<Review> getReviewsIterator();

    double getMeanRating();

    Set<Artist> getArtists();
}
