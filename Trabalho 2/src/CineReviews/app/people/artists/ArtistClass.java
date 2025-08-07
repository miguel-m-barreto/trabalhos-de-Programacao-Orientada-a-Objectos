package app.people.artists;

import app.comparators.ArtistComparator;
import app.comparators.ShowsComparator;
import app.people.AbstractPerson;
import app.shows.Show;

import java.util.Iterator;
import java.util.SortedSet;
import java.util.TreeSet;

public class ArtistClass extends AbstractPerson implements Artist {
    private final SortedSet<Show> shows;
    private final SortedSet<Artist> collaborations;
    private String birthDay;
    private String birthPlace;
    private boolean bioUpdated;

    public ArtistClass(String name) {
        super(name);
        birthDay = null;
        birthPlace = null;
        bioUpdated = false;
        shows = new TreeSet<>(new ShowsComparator());
        collaborations = new TreeSet<>(new ArtistComparator());
    }

    @Override
    public String getBirthday() {
        return birthDay;
    }

    @Override
    public String getBirthplace() {
        return birthPlace;
    }

    @Override
    public void setBirthDay(String birthDay) {
        this.birthDay = birthDay;
    }

    @Override
    public void setBirthPlace(String birthPlace) {
        this.birthPlace = birthPlace;
    }

    @Override
    public void setBio(String birthDay, String birthPlace) {
        setBirthDay(birthDay);
        setBirthPlace(birthPlace);
        bioUpdated = true;
    }

    @Override
    public boolean isBioUpdated() {
        return bioUpdated;
    }

    @Override
    public void addShow(Show show) {
        shows.add(show);
        collaborations.addAll(show.getActors());
        collaborations.add(show.getProducer());
        collaborations.remove(this);
    }

    @Override
    public Iterator<Show> getShowsIterator() {
        return shows.iterator();
    }

    @Override
    public SortedSet<Show> getShows() {
        return shows;
    }

    @Override
    public SortedSet<Artist> getCollaborations() {
        return collaborations;
    }

    @Override
    public boolean collaborates(Artist artist) {
        return collaborations.contains(artist);
    }


}
