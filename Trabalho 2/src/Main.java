import app.CineReviews;
import app.CineReviewsClass;
import app.exceptions.*;
import app.people.Person;
import app.people.admins.AdminUserClass;
import app.people.artists.Artist;
import app.people.users.CriticClass;
import app.people.users.NormalUser;
import app.reviews.Review;
import app.shows.Show;
import app.shows.movies.Movie;
import app.shows.movies.MovieClass;
import app.shows.series.Series;
import app.shows.series.SeriesClass;

import java.util.*;

import static consts.Consts.*;

public class Main {
    /**
     * Processes the command from the user.
     */
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        CineReviews cineReviews = new CineReviewsClass();
        String comm = getCommand(in);

        while (!comm.equals(EXIT)) {
            switch (comm) {
                case HELP:
                    System.out.println(HELP_COMMAND);
                    break;
                case REGISTER:
                    register(cineReviews, in);
                    break;
                case USER_LIST:
                    userList(cineReviews);
                    break;
                case ADD_MOVIE:
                    addShow(cineReviews, in, MOVIE);
                    break;
                case ADD_SERIES:
                    addShow(cineReviews, in, SERIES);
                    break;
                case LIST_SHOWS:
                    listShows(cineReviews);
                    break;
                case ADD_ARTIST_BIO:
                    addArtistBio(cineReviews, in);
                    break;
                case CREDITS:
                    credits(cineReviews, in);
                    break;
                case REVIEW:
                    review(cineReviews, in);
                    break;
                case REVIEWS:
                    reviews(cineReviews, in);
                    break;
                case GENRE:
                    genre(cineReviews, in);
                    break;
                case RELEASED:
                    released(cineReviews, in);
                    break;
                case AVOIDERS:
                    avoiders(cineReviews);
                    break;
                case FRIENDS:
                    friends(cineReviews);
                    break;
                default:
                    System.out.println(COMMAND_ERROR);
                    break;
            }
            comm = getCommand(in);
        }
        System.out.println(EXIT_MSG);
        in.close();
    }

    /**
     * gets the input from the user.
     *
     * @param in Scanner
     * @return the command from the user.
     */
    private static String getCommand(Scanner in) {
        String input;

        input = in.next().toUpperCase();
        return input;
    }

    /**
     * Registers a user in the system.
     *
     * @param cineReviews CineReviews object to register the user in.
     * @param in          Scanner
     */
    private static void register(CineReviews cineReviews, Scanner in) {
        String type = in.next().toUpperCase();
        String name = in.next();

        if (type.equals(ADMIN)) {
            String password = in.nextLine().trim();
            try {
                cineReviews.register(type, name, password);
                System.out.printf("User %s %s %s.\n", name, REGISTER_MSG, type.toLowerCase());
            } catch (AlreadyExistsException e) {
                System.out.printf("User %s %s\n", name, e.getMessage());
            }
        } else {
            try {
                cineReviews.register(type, name);
                System.out.printf("User %s %s %s.\n", name, REGISTER_MSG, type.toLowerCase());
            } catch (AlreadyExistsException e) {
                System.out.printf("User %s %s\n", name, e.getMessage());
            } catch (InvalidTypeException e) {
                System.out.println(e.getMessage());
            }
        }
    }


    /**
     * Prints the list of users in the system.
     *
     * @param cineReviews CineReviews object to get the list of users from.
     */
    private static void userList(CineReviews cineReviews) {
        if (cineReviews.isPeopleListEmpty()) {
            System.out.printf("%s.\n", EMPTY_USER_LIST);
        } else {
            System.out.printf("%s:\n", USER_LIST_MSG);
            for (Iterator<Person> i = cineReviews.getPeopleIterator(); i.hasNext(); ) {
                Person person = i.next();
                if (person instanceof AdminUserClass) {
                    System.out.printf("Admin %s has uploaded %d shows\n", person.getName(), ((AdminUserClass) person).getUploadedShowsNum());
                } else {
                    NormalUser normalUser = (NormalUser) person;
                    System.out.printf("User %s has posted %d reviews\n", normalUser.getName(), normalUser.getReviewsNum());
                }

            }
        }
    }

    /**
     * Prints the list of shows in the system.
     *
     * @param cineReviews CineReviews object to get the list of shows from.
     * @param in          Scanner
     * @param showType    the type of show to list.
     */
    private static void addShow(CineReviews cineReviews, Scanner in, String showType) {
        String user = in.next();
        String password = in.nextLine().trim();
        String title = in.nextLine().trim();
        String producer = in.nextLine().trim();
        int duration = in.nextInt(); //duration in minutes of a movie, or number of seasons of a series
        in.nextLine();// consume the \n
        String minAge = in.nextLine().toUpperCase().trim();
        int yearOfRelease = in.nextInt();
        int nGenres = in.nextInt() - 1;

        Set<String> genres = new HashSet<>();
        List<String> actors = new ArrayList<>();

        in.nextLine(); // consume the \n
        String mainGenre = in.nextLine().trim().toUpperCase();

        while (nGenres > 0) {
            String genreName = in.nextLine().trim().toUpperCase();
            genres.add(genreName);
            nGenres--;
        }

        int nActors = in.nextInt();
        in.nextLine(); // consume the \n

        while (nActors > 0) {
            String actorName = in.nextLine().trim();
            actors.add(actorName);
            nActors--;
        }

        try {
            int added = cineReviews.addShow(user, password, title, producer, duration, minAge, yearOfRelease, genres, actors, mainGenre, showType);

            if (showType.equals(MOVIE))
                System.out.printf("Movie %s (%d) %s [%d %s].\n", title, yearOfRelease, ADD_SHOW_MSG, added, ADDED_ARTISTS_MSG);
            else
                System.out.printf("Series %s (%d) %s [%d %s].\n", title, yearOfRelease, ADD_SHOW_MSG, added, ADDED_ARTISTS_MSG);
        } catch (AlreadyExistsException e) {
            System.out.printf("Show %s %s\n", title, e.getMessage());
        } catch (DoesNotExistException e) {
            System.out.printf("Admin %s %s\n", user, e.getMessage());
        } catch (InvalidPasswordException e) {
            System.out.println(e.getMessage());
        }

    }

    /**
     * Prints a list of Artists from a show.
     *
     * @param show Show object to list the artists from.
     */
    private static void listArtistsFromShow(Show show) {
        int maxNum = 3;
        for (Iterator<Artist> it = show.getArtistsIterator(); it.hasNext() && maxNum > 0; maxNum--) {
            Artist artist = it.next();
            if (!it.hasNext() || maxNum == 1) System.out.printf("%s", artist.getName());
            else System.out.printf("%s; ", artist.getName());
        }

    }

    /**
     * Capitalize first letters of a string.
     *
     * @param str String to capitalize.
     * @return Capitalized string.
     */
    private static String capitalizeString(String str) {
        String[] strings = str.split(" ");
        String newString = "";

        for (String capitalized : strings) {
            capitalized = String.valueOf(capitalized.charAt(0)).toUpperCase() + capitalized.substring(1).toLowerCase();
            newString += capitalized;
        }

        strings = newString.split("-");
        newString = "";

        for (String capitalized : strings) {
            capitalized = String.valueOf(capitalized.charAt(0)).toUpperCase() + capitalized.substring(1).toLowerCase();
            newString += capitalized + "-";
        }

        newString = newString.substring(0, newString.length() - 1);

        return newString;
    }

    /**
     * Prints the list of shows in the system.
     *
     * @param cineReviews CineReviews object to get the list of shows from.
     */
    private static void listShows(CineReviews cineReviews) {
        if (cineReviews.isShowsListEmpty()) {
            System.out.printf("%s.\n", EMPTY_SHOWS_LIST);
        } else {
            System.out.println("All shows:");
            for (Iterator<Show> i = cineReviews.getShowsIterator(); i.hasNext(); ) {
                Show show = i.next();

                if (show instanceof Movie) {
                    Movie movie = ((MovieClass) show);
                    System.out.printf("%s; %s; %d; %s; %d; %s; ", movie.getTitle(), movie.getProducer().getName(), movie.getDuration(), movie.getMinAge(), movie.getYearOfRelease(), capitalizeString(movie.getMainGenre().getName()));
                } else {
                    Series series = ((SeriesClass) show);
                    System.out.printf("%s; %s; %d; %s; %d; %s; ", series.getTitle(), series.getProducer().getName(), series.getNumberOfSeasons(), series.getMinAge(), series.getYearOfRelease(), capitalizeString(series.getMainGenre().getName()));
                }
                listArtistsFromShow(show);
                System.out.println();
            }
        }
    }

    /**
     * Adds an artist bio, if the artist does not exist, it creates it.
     *
     * @param cineReviews CineReviews object to get the list of shows from.
     * @param in          Scanner
     */
    private static void addArtistBio(CineReviews cineReviews, Scanner in) {
        String name = in.nextLine().trim();
        String birthday = in.nextLine().trim();
        String placeOfBirth = in.nextLine().trim();

        try {
            boolean created = cineReviews.addArtistBio(name, birthday, placeOfBirth);
            if (created) System.out.printf("%s %s.\n", name, CREATE_ARTIST_BIO_MSG);
            else System.out.printf("%s %s.\n", name, UPDATE_ARTIST_BIO_MSG);
        } catch (BioAlreadyExistsException e) {
            System.out.printf("Bio of %s %s!\n", name, e.getMessage());
        }
    }

    /**
     * Lists the bio and credits of an artist.
     *
     * @param cineReviews CineReviews object to get the list of shows from.
     * @param in          Scanner
     */
    private static void credits(CineReviews cineReviews, Scanner in) {
        String name = in.nextLine().trim();
        try {
            Iterator<Show> it = cineReviews.getArtistShows(name);
            Artist artist = cineReviews.getArtist(name);
            if (artist.isBioUpdated()) System.out.printf("%s\n%s\n", artist.getBirthday(), artist.getBirthplace());

            while (it.hasNext()) {
                Show show = it.next();

                if (show instanceof Movie) {
                    Movie movie = (Movie) show;
                    System.out.printf("%s; %s; ", movie.getTitle(), movie.getYearOfRelease());
                    if (movie.getProducer().equals(artist))
                        System.out.printf("%s [%s]\n", DIRECTOR.toLowerCase(), MOVIE.toLowerCase());
                    else System.out.printf("%s [%s]\n", ACTOR.toLowerCase(), MOVIE.toLowerCase());

                } else {
                    Series series = (Series) show;
                    System.out.printf("%s; %s; ", series.getTitle(), series.getYearOfRelease());
                    if (series.getProducer().equals(artist))
                        System.out.printf("%s [%s]\n", CREATOR.toLowerCase(), SERIES.toLowerCase());
                    else System.out.printf("%s [%s]\n", ACTOR.toLowerCase(), SERIES.toLowerCase());
                }
            }
        } catch (UnknownArtistException e) {
            System.out.printf("%s %s!\n", e.getMessage(), name);
        }
    }

    /**
     * Adds a review to the system.
     *
     * @param cineReviews CineReviews object to get the list of shows from.
     * @param in          Scanner
     */
    private static void review(CineReviews cineReviews, Scanner in) {
        String user = in.next();
        String title = in.nextLine().trim();
        String comment = in.nextLine().trim();
        String rating = in.next();
        try {
            int reviews = cineReviews.addReview(user, title, comment, rating);
            System.out.printf("Review for %s %s [%d reviews].\n", title, ADDED_REVIEW_MSG, reviews);
        } catch (DoesNotExistException e) {
            System.out.printf("User %s %s\n", user, e.getMessage());
        } catch (AdminReviewException e) {
            System.out.printf("Admin %s %s\n", user, e.getMessage());
        } catch (UnknownShowException e) {
            System.out.printf("Show %s %s\n", title, e.getMessage());
        } catch (AlreadyReviewedException e) {
            System.out.printf("%s %s %s!\n", user, e.getMessage(), title);
        }
    }

    /**
     * Prints the list of reviews of a show.
     *
     * @param cineReviews CineReviews object to get the list of shows from.
     * @param in          Scanner
     */
    private static void reviews(CineReviews cineReviews, Scanner in) {
        String title = in.nextLine().trim();

        try {
            Iterator<Review> it = cineReviews.getShowReviews(title);
            if (!it.hasNext()) System.out.printf("Show %s %s.\n", title, EMPTY_REVIEWS);
            else {
                Show show = cineReviews.getShow(title);
                String rating = String.format(Locale.US, "%.1f", show.getMeanRating());
                System.out.printf("Reviews of %s [%s]:\n", show.getTitle(), rating);
                while (it.hasNext()) {
                    Review review = it.next();
                    System.out.printf("Review of %s (%s): %s [%s]\n", review.getAuthor().getName(), review.getAuthor() instanceof CriticClass ? CRITIC.toLowerCase() : AUDIENCE.toLowerCase(), review.getComment(), review.getRating().toString().toLowerCase());
                }
            }
        } catch (UnknownShowException e) {
            System.out.printf("Show %s %s\n", title, e.getMessage());
        }
    }

    /**
     * Prints the list of shows of a genre.
     *
     * @param cineReviews CineReviews object to get the list of shows from.
     * @param in          Scanner
     */
    private static void genre(CineReviews cineReviews, Scanner in) {
        int numGenres = in.nextInt();
        in.nextLine(); // skip newline
        List<String> genreNames = new ArrayList<>(numGenres);

        try {
            for (int i = 0; i < numGenres; i++) {
                genreNames.add(in.nextLine().trim().toUpperCase());
            }

            Iterator<Show> it = cineReviews.getSameGenreShows(genreNames);

            System.out.printf("%s:\n", SEARCH_BY_GENRE_MSG);
            while (it.hasNext()) {
                Show show = it.next();
                String rating = String.format(Locale.US, "%.1f", show.getMeanRating());
                System.out.printf("%s %s by %s released on %d [%s]\n", show instanceof Movie ? "Movie" : "Series", show.getTitle(), show.getProducer().getName(), show.getYearOfRelease(), rating);
            }

        } catch (ShowsNotFoundException e) {
            System.out.printf("%s\n", e.getMessage());
        }

    }

    /**
     * Prints the list of shows released on a year.
     *
     * @param cineReviews CineReviews object to get the list of shows from.
     * @param in          Scanner
     */
    private static void released(CineReviews cineReviews, Scanner in) {
        int year = in.nextInt();
        in.nextLine(); // skip newline

        try {
            Iterator<Show> it = cineReviews.getShowsOnYear(year);

            System.out.printf("%s %d:\n", SEARCH_BY_YEAR_MSG, year);
            while (it.hasNext()) {
                Show show = it.next();
                String rating = String.format(Locale.US, "%.1f", show.getMeanRating());
                System.out.printf("%s %s by %s released on %d [%s]\n", show instanceof Movie ? "Movie" : "Series", show.getTitle(), show.getProducer().getName(), year, rating);
            }

        } catch (ShowsNotFoundException e) {
            System.out.printf("%s\n", e.getMessage());
        }

    }

    /**
     * Auxiliary method to iterate over the avoiders.
     *
     * @param subSet SortedSet of Artists to iterate over.
     */
    private static void iterateAvoidersAux(SortedSet<Artist> subSet) {
        Iterator<Artist> it = subSet.iterator();
        while (it.hasNext()) {
            Artist artist = it.next();
            System.out.printf("%s", artist.getName());
            if (it.hasNext()) System.out.print(", ");
        }
        System.out.print("\n");
    }

    /**
     * Prints the list of avoiders.
     *
     * @param cineReviews CineReviews object to get the list of avoiders from.
     */
    private static void avoiders(CineReviews cineReviews) {
        try {
            Iterator<SortedSet<Artist>> it = cineReviews.getAvoiders();
            SortedSet<Artist> first = it.next();
            System.out.printf("These %d %s:\n", first.size(), AVOIDERS_MSG);
            iterateAvoidersAux(first);
            while (it.hasNext()) {
                iterateAvoidersAux(it.next());
            }
        } catch (EmptyArtistsException | NoAvoidersException e) {
            System.out.printf("%s\n", e.getMessage());
        }
    }

    /**
     * Auxiliary method to iterate over the friends.
     *
     * @param subSets SortedSet of Artists to iterate over.
     */
    private static void iterateFriendsSubSets(SortedSet<Artist> subSets) {
        Iterator<Artist> it = subSets.iterator();

        while (it.hasNext()) {
            Artist artist = it.next();
            System.out.printf("%s", artist.getName());
            if (it.hasNext()) System.out.print(" and ");
        }

        System.out.print("\n");
    }

    /**
     * Prints the list of friends.
     *
     * @param cineReviews CineReviews object to get the list of friends from.
     */
    private static void friends(CineReviews cineReviews) {
        try {
            Iterator<SortedSet<Artist>> it = cineReviews.getFriends();
            SortedSet<Artist> first = it.next();
            System.out.printf("%s %d projects together:\n", FRIENDS_MSG, cineReviews.countCollaborations(first.first(), first.last()));
            iterateFriendsSubSets(first);
            while (it.hasNext()) {
                iterateFriendsSubSets(it.next());
            }
        } catch (EmptyArtistsException | NoCollaborationsException e) {
            System.out.printf("%s\n", e.getMessage());
        }
    }
}