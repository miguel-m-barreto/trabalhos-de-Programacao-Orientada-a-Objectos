package app.exceptions;

public class UnknownArtistException extends Throwable {
    public static final String message = "No information about";

    public UnknownArtistException() {
        super(message);
    }
}
