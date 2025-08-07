package app.shows.series;

import app.people.artists.Artist;
import app.shows.AbstractShow;
import app.shows.genres.Genre;

import java.util.ArrayList;
import java.util.Set;

public class SeriesClass extends AbstractShow implements Series {
    public int seasons;

    public SeriesClass(String title, Artist creator, int seasons, String minAge, int yearOfRelease, Set<Genre> genres, ArrayList<Artist> actors, Genre main) {
        super(title, creator, minAge, yearOfRelease, genres, actors, main);
        this.seasons = seasons;
    }

    @Override
    public int getNumberOfSeasons() {
        return seasons;
    }
}
