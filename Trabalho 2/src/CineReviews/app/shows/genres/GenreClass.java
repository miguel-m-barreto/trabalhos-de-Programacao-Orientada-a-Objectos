package app.shows.genres;

import app.shows.Show;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class GenreClass implements Genre {
    private final String name;
    private final Set<Show> shows;

    public GenreClass(String name) {
        this.name = name;
        shows = new HashSet<>();
    }

    public String getName() {
        return name;
    }

    @Override
    public void addShow(Show show) {
        shows.add(show);
    }

    public Iterator<Show> getShowsIt() {
        return shows.iterator();
    }

    @Override
    public Set<Show> getShows() {
        return shows;
    }
}
