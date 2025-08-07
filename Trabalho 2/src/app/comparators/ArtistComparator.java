package app.comparators;

import app.people.artists.Artist;

import java.util.Comparator;

public class ArtistComparator implements Comparator<Artist> {
    @Override
    public int compare(Artist o1, Artist o2) {
        return o1.getName().compareTo(o2.getName());
    }
}
