package app.shows.genres;

import app.shows.Show;

import java.util.Set;

public interface Genre {
    /**
     * @return the name of the genre
     */
    String getName();

    /**
     * add a show to the genre
     *
     * @param show the show to be added
     */
    void addShow(Show show);

    /**
     * @return a set of the shows of the genre
     */
    Set<Show> getShows();
}
