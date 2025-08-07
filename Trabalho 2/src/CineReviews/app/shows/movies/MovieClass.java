package app.shows.movies;

import app.people.artists.Artist;
import app.shows.AbstractShow;
import app.shows.genres.Genre;

import java.util.ArrayList;
import java.util.Set;

public class MovieClass extends AbstractShow implements Movie {
    private final int duration;

    public MovieClass(String title, Artist director, int duration, String minAge, int yearOfRelease, Set<Genre> genres, ArrayList<Artist> actors, Genre main) {
        super(title, director, minAge, yearOfRelease, genres, actors, main);
        this.duration = duration;
    }

    @Override
    public int getDuration() {
        return duration;
    }
}
