package app;

import app.exceptions.*;
import app.people.Person;
import app.people.artists.Artist;
import app.reviews.Review;
import app.shows.Show;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

public interface CineReviews {
    /**
     * register a new person (critic or audience)
     *
     * @param type type of the person to be registered (CRITIC or AUDIENCE)
     * @param name name of the person to be registered
     * @throws InvalidTypeException   if the type is not CRITIC or AUDIENCE
     * @throws AlreadyExistsException if the person already exists
     */
    void register(String type, String name) throws InvalidTypeException, AlreadyExistsException;

    /**
     * register a new admin
     *
     * @param type     type of the person to be registered (ADMIN)
     * @param name     name of the person to be registered
     * @param password password of the person to be registered
     * @throws AlreadyExistsException if the person already exists
     */
    void register(String type, String name, String password) throws AlreadyExistsException;

    /**
     * Adds a review to the show
     *
     * @param username username of the person who adds the review (critic or audience)
     * @param title    show title
     * @param comment  show comment
     * @param Rating   show rating
     * @return
     */
    int addReview(String username, String title, String comment, String Rating) throws AdminReviewException, DoesNotExistException, AlreadyReviewedException, UnknownShowException;

    /**
     * get a person by name from the people list (critic, audience or admin)
     *
     * @param name name of the person to be returned
     * @return the person with the given name
     */
    Person getPerson(String name);

    /**
     * get the artist by name (key)
     *
     * @param artistName the name of the artist
     * @return the artist
     */
    Artist getArtist(String artistName);

    /**
     * get the show by title (key)
     *
     * @param title the title of the show
     * @return the show
     */
    Show getShow(String title);

    /**
     * check if a person with the given name exists in the people list
     *
     * @param name name of the person to be checked
     * @return true if the person exists, false otherwise
     */
    boolean hasPerson(String name);

    /**
     * check if the people list is empty
     *
     * @return true if the people list is empty, false otherwise
     */
    boolean isPeopleListEmpty();

    /**
     * get an iterator for the people list
     *
     * @return an iterator for the people list
     */
    Iterator<Person> getPeopleIterator();

    int addShow(String username, String password, String title, String director, int duration, String minAge, int yearOfRelease, Set<String> genresToAdd, ArrayList<String> actors, String mainGenre, String showType) throws InvalidPasswordException, DoesNotExistException, AlreadyExistsException;

    boolean hasArtist(String name);

    boolean hasShow(String title);

    boolean hasGenre(String genre);

    boolean isArtistsListEmpty();

    boolean isShowsListEmpty();

    Iterator<Show> getShowsIterator();

    boolean addArtistBio(String name, String birthday, String placeOfBirth) throws BioAlreadyExistsException;

    Iterator<Show> getArtistShows(String name) throws UnknownArtistException;

    Iterator<Review> getShowReviews(String title) throws UnknownShowException;

    Iterator<Show> getSameGenreShows(ArrayList<String> genreNames) throws ShowsNotFoundException;

    Iterator<Show> getShowsOnYear(int year) throws ShowsNotFoundException;

    Iterator<SortedSet<Artist>> getAvoiders() throws EmptyArtistsException, NoAvoidersException;

    Iterator<SortedSet<Artist>> getFriends() throws EmptyArtistsException, NoCollaborationsException;

    int countCollaborations(Artist artist1, Artist artist2);
}
