package app.shows.genres;

import app.shows.Show;

import java.util.Iterator;
import java.util.Set;

public interface Genre {
    /**
     * @return the name of the genre
     */
    String getName();

    void addShow(Show show);

    Iterator<Show> getShowsIt();

    Set<Show> getShows();
}
