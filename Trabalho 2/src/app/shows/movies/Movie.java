package app.shows.movies;

import app.shows.Show;

public interface Movie extends Show {
    /**
     * @return the duration of the movie
     */
    int getDuration();
}
