package app.people.artists;

import app.people.Person;
import app.shows.Show;

import java.util.Iterator;
import java.util.SortedSet;

public interface Artist extends Person {
    /**
     * @return the birthday of the artist
     */
    String getBirthday();

    /**
     * @return the birthplace of the artist
     */
    String getBirthplace();

    /**
     * Sets the birthday of the artist
     *
     * @param birthDay the birthday of the artist
     */
    void setBirthDay(String birthDay);

    /**
     * Sets the birthplace of the artist
     *
     * @param birthPlace the birthplace of the artist
     */
    void setBirthPlace(String birthPlace);

    /**
     * Sets the bio of the artist
     *
     * @param birthDay   the birthday of the artist
     * @param birthPlace the birthplace of the artist
     */
    void setBio(String birthDay, String birthPlace);

    /**
     * @return if the bio of the artist is updated
     */
    boolean isBioUpdated();

    /**
     * adds a show to the shows of the artist
     */
    void addShow(Show show);

    /**
     * @return an Iterator of shows of the artist
     */
    Iterator<Show> getShowsIterator();

    /**
     * @return the shows of the artist
     */
    SortedSet<Show> getShows();

    /**
     * @return the collaborations of the artist
     */
    SortedSet<Artist> getCollaborations();
}
