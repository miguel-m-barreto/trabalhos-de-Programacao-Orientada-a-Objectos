package app.shows.series;

import app.shows.Show;

public interface Series extends Show {
    /**
     * @return the number of seasons of the series
     */
    int getNumberOfSeasons();
}
