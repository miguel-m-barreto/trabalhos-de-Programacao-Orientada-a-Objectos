package app.shows;

import app.comparators.ReviewComparator;
import app.people.artists.Artist;
import app.people.users.CriticClass;
import app.reviews.Review;
import app.shows.genres.Genre;

import java.util.*;

public abstract class AbstractShow implements Show {

    protected final String title;
    protected final Artist producer;
    protected final String minAge;
    protected final int yearOfRelease;
    protected final Genre mainGenre;
    protected final Set<Genre> genres;
    protected final List<Artist> actors;
    protected final SortedSet<Review> reviews;
    protected int totalRating;
    protected int toDivideRating;

    public AbstractShow(String title, Artist producer, String minAge, int yearOfRelease, Set<Genre> genres, List<Artist> actors, Genre mainGenre) {
        this.title = title;
        this.producer = producer;
        this.minAge = minAge;
        this.yearOfRelease = yearOfRelease;
        this.mainGenre = mainGenre;
        this.genres = genres;
        this.actors = actors;
        totalRating = 0;
        toDivideRating = 0;

        reviews = new TreeSet<>(new ReviewComparator());

        addToActorsInit();
        addToGenresInit();
    }

    public String getTitle() {
        return title;
    }

    public int getYearOfRelease() {
        return yearOfRelease;
    }

    public Set<Genre> getGenres() {
        return genres;
    }

    public List<Artist> getActors() {
        return actors;
    }

    public Artist getProducer() {
        return producer;
    }

    public Genre getMainGenre() {
        return mainGenre;
    }

    public String getMinAge() {
        return minAge;
    }

    @Override
    public Iterator<Artist> getArtistsIterator() {
        return actors.iterator();
    }

    @Override
    public void addReview(Review review) {
        reviews.add(review);
        sumRating(review);
    }

    public int getNumReviews() {
        return reviews.size();
    }

    public Iterator<Review> getReviewsIterator() {
        return reviews.iterator();
    }

    public double getMeanRating() {
        if (toDivideRating == 0) {
            return 0;
        }
        return (double) totalRating / toDivideRating;
    }

    public Set<Artist> getArtists() {
        Set<Artist> artists = new HashSet<>();
        artists.add(producer);
        artists.addAll(actors);
        return artists;
    }

    /**
     * Adds this show to the actors' shows and the producer's shows.
     * This method is only called in the constructor.
     */
    private void addToActorsInit() {
        producer.addShow(this);

        for (Artist a : actors) {
            a.addShow(this);
        }
    }

    /**
     * Adds this show to the genres' shows.
     * This method is only called in the constructor.
     */
    private void addToGenresInit() {
        mainGenre.addShow(this);

        for (Genre genre : genres) {
            genre.addShow(this);
        }
    }

    /**
     * Adds the rating of the review to the total rating of the show.
     *
     * @param review the review to add
     */
    private void sumRating(Review review) {
        if (review.getAuthor() instanceof CriticClass) {
            totalRating += review.getRating().getValue() * 5;
            toDivideRating += 5;
        } else {
            totalRating += review.getRating().getValue();
            toDivideRating++;
        }
    }
}