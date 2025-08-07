package app;

import app.exceptions.*;
import app.people.Person;
import app.people.artists.Artist;
import app.reviews.Review;
import app.shows.Show;

import java.util.Iterator;
import java.util.List;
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
     * @return the number of reviews of the show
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

    /**
     * Adds a show to the shows list
     *
     * @param username      the username of the admin
     * @param password      the password of the admin
     * @param title         the title of the show
     * @param director      the director of the show
     * @param duration      the duration of the show
     * @param minAge        the minimum age of the show
     * @param yearOfRelease the year of release of the show
     * @param genresToAdd   the genres of the show
     * @param actors        the actors of the show
     * @param mainGenre     the main genre of the show
     * @param showType      the type of the show
     * @return the number of artists that were created in the system
     * @throws InvalidPasswordException if the password is invalid
     * @throws DoesNotExistException    if the admin does not exist
     * @throws AlreadyExistsException   if the show already exists
     */
    int addShow(String username, String password, String title, String director, int duration, String minAge, int yearOfRelease, Set<String> genresToAdd, List<String> actors, String mainGenre, String showType) throws InvalidPasswordException, DoesNotExistException, AlreadyExistsException;

    /**
     * checks if the artist exists in the system
     *
     * @param name the name of the artist
     * @return true if the artist exists, false otherwise
     */
    boolean hasArtist(String name);

    /**
     * checks if the show exists in the system
     *
     * @param title the title of the show
     * @return true if the show exists, false otherwise
     */
    boolean hasShow(String title);

    /**
     * checks if the genre exists in the system
     *
     * @param genre the genre to be checked
     * @return true if the genre exists, false otherwise
     */
    boolean hasGenre(String genre);

    /**
     * checks if the shows list is empty
     *
     * @return true if the shows list is empty, false otherwise
     */
    boolean isShowsListEmpty();

    /**
     * get an iterator for the shows list
     *
     * @return an iterator for the shows list
     */
    Iterator<Show> getShowsIterator();

    /**
     * add a bio to an artist in the system (if the artist does not exist, it is created)
     *
     * @param name         the name of the artist
     * @param birthday     the birthday of the artist
     * @param placeOfBirth the place of birth of the artist
     * @return true if the bio was added, false otherwise
     * @throws BioAlreadyExistsException if the bio already exists
     */
    boolean addArtistBio(String name, String birthday, String placeOfBirth) throws BioAlreadyExistsException;

    /**
     * get the iterator for the artists in the system
     *
     * @param name the name of the artist
     * @return the iterator for the artists in the system
     * @throws UnknownArtistException if the artist does not exist
     */
    Iterator<Show> getArtistShows(String name) throws UnknownArtistException;

    /**
     * get the iterator for the reviews of a show
     *
     * @param title the title of the show
     * @return the iterator for the reviews of a show
     * @throws UnknownShowException if the show does not exist
     */
    Iterator<Review> getShowReviews(String title) throws UnknownShowException;

    /**
     * get the iterator of shows that have the same genre as the given genre
     *
     * @param genreNames the name of the genre
     * @return the iterator of shows that have the same genre as the given genre
     * @throws ShowsNotFoundException if there are no shows with the given genre
     */
    Iterator<Show> getSameGenreShows(List<String> genreNames) throws ShowsNotFoundException;

    /**
     * get the iterator of shows that have the same year of release as the given year
     *
     * @param year the year of release of the show
     * @return the iterator of shows that have the same year of release as the given year
     * @throws ShowsNotFoundException if there are no shows with that year of release
     */
    Iterator<Show> getShowsOnYear(int year) throws ShowsNotFoundException;

    /**
     * get the iterator of avoiders (artists that have not collaborated with other artists)
     *
     * @return the iterator of avoiders (artists that have not collaborated with other artists)
     * @throws EmptyArtistsException if there are no artists in the system.
     * @throws NoAvoidersException   if there are no avoiders in the system.
     */
    Iterator<SortedSet<Artist>> getAvoiders() throws EmptyArtistsException, NoAvoidersException;

    /**
     * Returns the artists that have the most collaborations with other artists.
     *
     * @return the artists that have the most collaborations with other artists.
     * @throws EmptyArtistsException     if there are no artists in the system.
     * @throws NoCollaborationsException if there are no collaborations in the system.
     */
    Iterator<SortedSet<Artist>> getFriends() throws EmptyArtistsException, NoCollaborationsException;

    /**
     * Returns the number of collaborations between two artists.
     *
     * @param artist1 the first artist
     * @param artist2 the second artist
     * @return the number of collaborations between two artists.
     */
    int countCollaborations(Artist artist1, Artist artist2);
}
