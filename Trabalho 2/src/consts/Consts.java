package consts;

public final class Consts {
    //Commands
    public static final String HELP = "HELP";
    public static final String EXIT = "EXIT";
    public static final String REGISTER = "REGISTER";
    public static final String USER_LIST = "USERS";
    public static final String ADD_MOVIE = "MOVIE";
    public static final String ADD_SERIES = "SERIES";
    public static final String LIST_SHOWS = "SHOWS";
    public static final String ADD_ARTIST_BIO = "ARTIST";
    public static final String CREDITS = "CREDITS";
    public static final String REVIEWS = "REVIEWS";
    public static final String RELEASED = "RELEASED";
    public static final String AVOIDERS = "AVOIDERS";
    public static final String FRIENDS = "FRIENDS";

    //TYPES
    public static final String ADMIN = "ADMIN";
    public static final String CRITIC = "CRITIC";
    public static final String AUDIENCE = "AUDIENCE";
    public static final String ACTOR = "ACTOR";
    public static final String DIRECTOR = "DIRECTOR";
    public static final String CREATOR = "CREATOR";
    public static final String GENRE = "GENRE";
    public static final String MOVIE = "MOVIE";
    public static final String REVIEW = "REVIEW";
    public static final String SERIES = "SERIES";
    public static final String SHOW = "SHOW";
    public static final String USER = "USER";

    //Output
    public static final String COMMAND_ERROR = "Unknown command. Type help to see available commands.";
    public static final String EXIT_MSG = "Bye!";
    public static final String REGISTER_MSG = "was registered as";
    public static final String EMPTY_USER_LIST = "No users registered";
    public static final String ADD_SHOW_MSG = "was uploaded";
    public static final String ADDED_ARTISTS_MSG = "new artists were created";
    public static final String EMPTY_SHOWS_LIST = "No shows have been uploaded";
    public static final String USER_LIST_MSG = "All registered users";
    public static final String UPDATE_ARTIST_BIO_MSG = "bio was updated";
    public static final String CREATE_ARTIST_BIO_MSG = "bio was created";
    public static final String ADDED_REVIEW_MSG = "was registered";
    public static final String EMPTY_REVIEWS = "has no reviews";
    public static final String SEARCH_BY_GENRE_MSG = "Search by genre";
    public static final String SEARCH_BY_YEAR_MSG = "Shows released on";
    public static final String AVOIDERS_MSG = "artists never worked together";
    public static final String FRIENDS_MSG = "These artists have worked on";

    // COMMAND INFO
    public static final String HELP_COMMAND =
            "register - registers a user in the system"
                    + "\nusers - lists all registered users"
                    + "\nmovie - uploads a new movie"
                    + "\nseries - uploads a new series"
                    + "\nshows - lists all shows"
                    + "\nartist - adds bio information about an artist"
                    + "\ncredits - lists the bio and credits of an artist"
                    + "\nreview - adds a review to a show"
                    + "\nreviews - lists the reviews of a show"
                    + "\ngenre - lists shows of given genres"
                    + "\nreleased - lists shows released in a given year"
                    + "\navoiders - lists artists that have no common projects"
                    + "\nfriends - lists artists that have more projects together"
                    + "\nhelp - shows the available commands"
                    + "\nexit - terminates the execution of the program";
}
