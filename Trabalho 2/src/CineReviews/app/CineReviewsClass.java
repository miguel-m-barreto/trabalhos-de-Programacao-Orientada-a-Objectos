package app;

import app.comparators.*;
import app.exceptions.*;
import app.people.Person;
import app.people.admins.AdminUser;
import app.people.admins.AdminUserClass;
import app.people.artists.Artist;
import app.people.artists.ArtistClass;
import app.people.users.AudienceClass;
import app.people.users.CriticClass;
import app.people.users.NormalUser;
import app.reviews.Review;
import app.reviews.ReviewClass;
import app.shows.Show;
import app.shows.genres.Genre;
import app.shows.genres.GenreClass;
import app.shows.movies.MovieClass;
import app.shows.series.SeriesClass;

import java.util.*;

import static consts.Consts.*;

public class CineReviewsClass implements CineReviews {

    /**
     * The people in the system.
     * Key: person name
     * Value: Person object
     * Sorted alphabetically, ignoring case.
     */
    private final SortedMap<String, Person> people;
    /**
     * The shows in the system.
     * Key: show title
     * Value: Show object
     * Sorted alphabetically, ignoring case.
     */
    private final SortedMap<String, Show> shows;

    /**
     * The artists in the system.
     * Key: artist name
     * Value: Artist object
     * there is no need to be sorted alphabetically.
     */
    private final Map<String, Artist> artists;

    /**
     * The genres in the system.
     * Key: genre name
     * Value: Artist object
     * there is no need to be sorted alphabetically.
     */
    private final Map<String, Genre> genres;

    public CineReviewsClass() {
        people = new TreeMap<>(new IgnoreCaseComparator<>());
        shows = new TreeMap<>(new IgnoreCaseComparator<>());
        artists = new HashMap<>();
        genres = new HashMap<>();
    }

    private void addToMap(String name, Person person) throws AlreadyExistsException {
        if (hasPerson(name)) {
            throw new AlreadyExistsException();
        }
        people.put(name, person);
    }

    @Override
    public void register(String type, String name) throws InvalidTypeException, AlreadyExistsException {
        if (type.equals(CRITIC)) {
            addToMap(name, new CriticClass(name));
        } else if (type.equals(AUDIENCE)) {
            addToMap(name, new AudienceClass(name));
        } else {
            throw new InvalidTypeException();
        }
    }

    @Override
    public void register(String type, String name, String password) throws AlreadyExistsException {
        addToMap(name, new AdminUserClass(name, password));
    }

    @Override
    public int addReview(String username, String title, String comment, String rating) throws AdminReviewException, DoesNotExistException, AlreadyReviewedException, UnknownShowException {
        if (!hasPerson(username)) {
            throw new DoesNotExistException();
        }

        Person aux = getPerson(username);

        if (aux instanceof AdminUser) {
            throw new AdminReviewException();
        }

        NormalUser person = (NormalUser) aux;

        if (!shows.containsKey(title)) {
            throw new UnknownShowException();
        }

        Show show = getShow(title);

        if (person.alreadyReviewed(show)) {
            throw new AlreadyReviewedException();
        }

        Review review = new ReviewClass(person, show, comment, rating);

        person.addReview(review);
        show.addReview(review);

        return show.getNumReviews();
    }

    @Override
    public Person getPerson(String name) {
        return people.get(name);
    }

    @Override
    public Artist getArtist(String actorName) {
        return artists.get(actorName);
    }

    @Override
    public Show getShow(String title) {
        return shows.get(title);
    }

    @Override
    public boolean hasPerson(String name) {
        return people.containsKey(name);
    }

    @Override
    public boolean isPeopleListEmpty() {
        return people.isEmpty();
    }

    @Override
    public Iterator<Person> getPeopleIterator() {
        return people.values().iterator();
    }

    @Override
    public int addShow(String username, String password, String title, String director, int duration, String minAge, int yearOfRelease, Set<String> genresToAdd, ArrayList<String> actors, String mainGenre, String showType) throws InvalidPasswordException, DoesNotExistException, AlreadyExistsException {
        if (!logIn(username, password)) {
            throw new InvalidPasswordException();
        }

        if (hasShow(title)) {
            throw new AlreadyExistsException();
        }

        int lastSize = artists.size();
        ArrayList<Artist> actorsArray = getArtistsArray(actors);
        Set<Genre> genresSet = getGenresSet(genresToAdd);

        Artist producer = getOrCreateArtist(director);

        Genre main = getOrCreateGenres(mainGenre);
        genresSet.add(main);

        Show newShow;
        if (showType.equalsIgnoreCase(MOVIE))
            newShow = new MovieClass(title, producer, duration, minAge, yearOfRelease, genresSet, actorsArray, main);
        else newShow = new SeriesClass(title, producer, duration, minAge, yearOfRelease, genresSet, actorsArray, main);

        shows.put(title, newShow);
        getAdmin(username).uploadShow(newShow);

        return artists.size() - lastSize;
    }

    @Override
    public boolean hasArtist(String name) {
        return artists.containsKey(name);
    }

    @Override
    public boolean hasShow(String title) {
        return shows.containsKey(title);
    }

    @Override
    public boolean hasGenre(String genre) {
        if (genres.isEmpty()) return false;
        return genres.containsKey(genre);
    }

    @Override
    public boolean isArtistsListEmpty() {
        return artists.isEmpty();
    }

    @Override
    public boolean isShowsListEmpty() {
        return shows.isEmpty();
    }

    @Override
    public Iterator<Show> getShowsIterator() {
        return shows.values().iterator();
    }

    @Override
    public boolean addArtistBio(String name, String birthday, String placeOfBirth) throws BioAlreadyExistsException {
        int lastSize = artists.size();

        Artist artist = getOrCreateArtist(name);

        if (artist.isBioUpdated()) throw new BioAlreadyExistsException();

        artist.setBio(birthday, placeOfBirth);

        //added artist? if yes return true else false (false if artist already exists)
        return artists.size() - lastSize != 0;
    }


    @Override
    public Iterator<Show> getArtistShows(String name) throws UnknownArtistException {
        if (!hasArtist(name)) throw new UnknownArtistException();
        return getArtist(name).getShowsIterator();
    }

    @Override
    public Iterator<Review> getShowReviews(String title) throws UnknownShowException {
        if (!hasShow(title)) throw new UnknownShowException();
        return getShow(title).getReviewsIterator();
    }

    @Override
    public Iterator<Show> getSameGenreShows(ArrayList<String> genreNames) throws ShowsNotFoundException {
        SortedSet<Show> sortedShows = new TreeSet<>(new ShowComparatorToGenre());
        Set<Show> allShows = new HashSet<>();

        if (genreNames.size() == 1) {
            sortedShows.addAll(getGenre(genreNames.get(0)).getShows());
            return sortedShows.iterator();
        } else {
            for (String genreName : genreNames) {
                if (!hasGenre(genreName)) {
                    genres.put(genreName, new GenreClass(genreName));
                }
                Genre genre = getGenre(genreName);

                if (allShows.isEmpty()) {
                    allShows.addAll(genre.getShows());
                    continue;
                }

                for (Show show : genre.getShows()) {
                    if (allShows.contains(show)) {
                        sortedShows.add(show);
                    }
                    allShows.add(show);
                }
            }
        }

        if (sortedShows.isEmpty()) {
            throw new ShowsNotFoundException();
        }

        return sortedShows.iterator();
    }

    @Override
    public Iterator<Show> getShowsOnYear(int year) throws ShowsNotFoundException {
        if (shows.isEmpty()) throw new ShowsNotFoundException();

        SortedSet<Show> sortedShows = new TreeSet<>(new RatingComparator());
        for (Show show : shows.values()) {
            if (show.getYearOfRelease() == year) {
                sortedShows.add(show);
            }
        }

        if (sortedShows.isEmpty()) {
            throw new ShowsNotFoundException();
        }

        return sortedShows.iterator();
    }

    @Override
    public Iterator<SortedSet<Artist>> getAvoiders() throws EmptyArtistsException, NoAvoidersException {
        if (artists.isEmpty()) throw new EmptyArtistsException();

        SortedSet<SortedSet<Artist>> artistAvoiders = new TreeSet<>(new SizeComparator());
        artistAvoiders.addAll(avoiders());

        SortedSet<SortedSet<Artist>> subSets = new TreeSet<>(new SizeComparator());
        subSets.add(new TreeSet<>(new ArtistComparator()));
        for (SortedSet<Artist> set : artistAvoiders) {
            if (set.size() == subSets.first().size()) {
                subSets.add(set);
            } else if (set.size() > subSets.first().size()) {
                subSets.clear();
                subSets.add(set);
            }
        }

        if (subSets.first().size() <= 1) {
            throw new NoAvoidersException();
        }

        return subSets.iterator();
    }

    @Override
    public Iterator<SortedSet<Artist>> getFriends() throws EmptyArtistsException, NoCollaborationsException {
        if (artists.isEmpty()) throw new EmptyArtistsException();

        SortedMap<SortedSet<Artist>, Integer> collaborations = new TreeMap<>(new SizeComparator());
        collaborations.putAll(collaborations());

        if (collaborations.isEmpty()) throw new NoCollaborationsException();

        int maxCollaborations = 0;
        for (int value : collaborations.values()) {
            if (value > maxCollaborations) {
                maxCollaborations = value;
            }
        }

        SortedSet<SortedSet<Artist>> artistPairs = new TreeSet<>(new SizeComparator());
        for (Map.Entry<SortedSet<Artist>, Integer> entry : collaborations.entrySet()) {
            if (entry.getValue() == maxCollaborations) {
                SortedSet<Artist> artistPair = entry.getKey();
                artistPairs.add(artistPair);
            }
        }

        return artistPairs.iterator();
    }

    @Override
    public int countCollaborations(Artist artist1, Artist artist2) {
        int count = 0;
        for (Show show : shows.values()) {
            if (show.getArtists().contains(artist1) && show.getArtists().contains(artist2)) {
                count++;
            }
        }
        return count;
    }

    private SortedSet<SortedSet<Artist>> avoiders() {
        SortedSet<SortedSet<Artist>> avoids = new TreeSet<>(new SizeComparator());
        avoids.addAll(allGroups());
        return avoids;
    }

    private SortedSet<SortedSet<Artist>> allGroups() {
        SortedSet<SortedSet<Artist>> subSets = new TreeSet<>(new SizeComparator());
        subSets.add(new TreeSet<>(new ArtistComparator()));

        for (Artist artist : artists.values()) {
            SortedSet<SortedSet<Artist>> current = new TreeSet<>(new SizeComparator());
            for (SortedSet<Artist> set : subSets) {
                SortedSet<Artist> newSet = new TreeSet<>(set);
                newSet.add(artist);
                if (!haveCollaborations(newSet)) {
                    current.add(newSet);
                }
            }
            subSets.addAll(current);
        }

        return subSets;
    }

    private boolean haveCollaborations(SortedSet<Artist> set) {
        for (Artist artist : set) {
            for (Artist collaborator : artist.getCollaborations()) {
                if (set.contains(collaborator)) {
                    return true;
                }
            }
        }
        return false;
    }


    private SortedMap<SortedSet<Artist>, Integer> collaborations() {
        SortedMap<SortedSet<Artist>, Integer> collaborations = new TreeMap<>(new SizeComparator());

        for (Artist artist1 : artists.values()) {
            for (Artist artist2 : artists.values()) {
                if (artist1 != artist2) {
                    int collaborationCount = countCollaborations(artist1, artist2);
                    if (collaborationCount > 0) {
                        SortedSet<Artist> artistPair = new TreeSet<>(new ArtistComparator());
                        artistPair.add(artist1);
                        artistPair.add(artist2);
                        collaborations.put(artistPair, collaborationCount);
                    }
                }
            }
        }

        return collaborations;
    }

    /**
     * Check if the Admin exists and if the login password is correct
     *
     * @param name     the name of the Admin
     * @param password the password of the Admin
     * @return true if the password is correct, false otherwise
     */
    private boolean logIn(String name, String password) throws DoesNotExistException {
        if (!hasPerson(name) || !(getPerson(name) instanceof AdminUser)) {
            throw new DoesNotExistException();
        }

        AdminUser person = getAdmin(name);
        return person.getPassword().equals(password);
    }

    /**
     * get Genres set from a set of genres names
     *
     * @param genresToAdd a set of genres to add
     * @return a set of genres
     */
    private Set<Genre> getGenresSet(Set<String> genresToAdd) {
        Set<Genre> genresSet = new HashSet<>();
        for (String genreName : genresToAdd) {
            if (!hasGenre(genreName)) {
                Genre genre = new GenreClass(genreName);
                genres.put(genreName, genre);
                genresSet.add(genre);
            } else {
                genresSet.add(getGenre(genreName));
            }
        }
        return genresSet;
    }

    /**
     * get Artists array from a set of artists names
     *
     * @param artistNames a set of artist to add
     * @return an arrayList of artists
     */
    private ArrayList<Artist> getArtistsArray(ArrayList<String> artistNames) {
        ArrayList<Artist> toMovie = new ArrayList<>();
        for (String artistName : artistNames) {
            if (!hasArtist(artistName)) {
                Artist actor = new ArtistClass(artistName);
                artists.put(artistName, actor);
                toMovie.add(actor);
            } else {
                toMovie.add(getArtist(artistName));
            }
        }
        return toMovie;
    }

    /**
     * check if the genre is in the system already or not by his name (key)
     * if not, create a new genre and add it to the system
     *
     * @param genreName the name of the genre
     * @return the genre
     */
    private Genre getOrCreateGenres(String genreName) {
        if (hasGenre(genreName)) {
            return getGenre(genreName);
        } else {
            Genre newGenre = new GenreClass(genreName);
            genres.put(genreName, newGenre);
            return newGenre;
        }
    }

    /**
     * check if the artist is in the system already or not by his name (key)
     * if not, create a new artist and add it to the system
     * if yes, return the artist
     *
     * @param artist the name of the artist
     * @return the artist (new or existing)
     */
    private Artist getOrCreateArtist(String artist) {
        if (hasArtist(artist)) {
            return getArtist(artist);
        } else {
            Artist newArtist = new ArtistClass(artist);
            artists.put(artist, newArtist);
            return newArtist;
        }
    }

    /**
     * get the genre by name (key)
     *
     * @param genreName the name of the genre
     * @return the genre
     */
    private Genre getGenre(String genreName) {
        return genres.get(genreName);
    }

    /**
     * get the admin by name (key)
     *
     * @param name the name of the admin
     * @return the admin
     */
    private AdminUser getAdmin(String name) {
        return (AdminUser) people.get(name);
    }

}



/*
    private SortedSet<SortedSet<Artist>> getCombinationsBetweenTwoSets(SortedSet<Artist> first, SortedSet<Artist> second) {
        SortedSet<SortedSet<Artist>> combination = new TreeSet<>(new SetSizeComparator());

        if (!first.equals(second)) {
            for (Artist fstA : first) {
                for (Artist sndA : second) {
                    SortedSet<Artist> subSet = new TreeSet<>(new ArtistComparator());

                    if (!fstA.collaborates(sndA)) {
                        subSet.add(fstA);
                        subSet.add(sndA);
                    }

                    combination.add(subSet);
                }
            }
        } else {
            for (Artist fstA : first) {
                SortedSet<Artist> subSet = new TreeSet<>(new ArtistComparator());
                subSet.add(fstA);
                combination.add(subSet);
            }
        }
        return combination;
    }

    private SortedSet<SortedSet<Artist>> avoiders() throws NoAvoidersException {
        SortedSet<SortedSet<Artist>> avoiders = new TreeSet<>(new SetSizeComparator());

        avoiders.add(allSingles());
        for (SortedSet<Artist> first : collaborations()) {
            for (SortedSet<Artist> second : collaborations()) {
                avoiders.addAll(getCombinationsBetweenTwoSets(first, second));
            }
        }

        for (SortedSet<Artist> avoider : avoiders) {
            avoider.addAll(allSingles());
        }

        SortedSet<SortedSet<Artist>> aux = new TreeSet<>(new SetSizeComparator());
        for (SortedSet<Artist> avoider : avoiders) {
            if (aux.isEmpty() || avoider.size() == aux.first().size())
                aux.add(avoider);
            else if (avoider.size() > aux.first().size()) {
                aux.clear();
                aux.add(avoider);
            }
        }

        for (SortedSet<Artist> artist : collaborations()) {
            System.out.println("\nColaborações:");
            for (Artist a : artist)
                System.out.print(a.getName() + " ");
        }

        System.out.println("\nSingles:");
        for (Artist a : allSingles()) {

            System.out.print(a.getName() + " ");
        }
        System.out.println();

        if (avoiders.isEmpty() || aux.first().size() == 1) {
            throw new NoAvoidersException();
        }

        return aux;
    }
*/
/*
    private SortedSet<SortedSet<Artist>> avoiders() throws NoAvoidersException {
        SortedSet<SortedSet<Artist>> avoiders = new TreeSet<>(new SetSizeComparator());

        for (Artist artist : artists.values()) {
            SortedSet<Artist> aux = new TreeSet<>(new ArtistComparator());
            aux.addAll(artists.values());

            aux.removeAll(artist.getCollaborations());
            avoiders.add(aux);
        }

        SortedSet<SortedSet<Artist>> collabs = collaborations();
        SortedSet<SortedSet<Artist>> avoidersAux = new TreeSet<>(new SetSizeComparator());

        if (collabs.isEmpty()) {
            avoidersAux.add(avoiders.first());
            return avoidersAux;
        }

        Iterator<SortedSet<Artist>> iterator = avoiders.iterator();

        for (SortedSet<Artist> collab : collabs) {
            for (Artist artist : collab) {
                SortedSet<Artist> aux = new TreeSet<>(new ArtistComparator());
                aux.add(artist);
                for (Artist artist1 : artists.values()) {
                    if (!artist.collaborates(artist1)) {
                        aux.add(artist1);
                    }
                }

                if (avoidersAux.isEmpty() || aux.size() > avoidersAux.first().size()) {
                    avoidersAux.clear();
                    avoidersAux.add(aux);
                } else if (aux.size() == avoidersAux.first().size()) {
                    avoidersAux.add(aux);
                }
            }
        }

        if (avoidersAux.isEmpty() || avoidersAux.first().size() == 1) {
            throw new NoAvoidersException();
        }

        return collabs;
    }

 */