package app.exceptions;

public class EmptyArtistsException extends Throwable {
    private static final String MESSAGE = "No artists yet!";

    public EmptyArtistsException() {
        super(MESSAGE);
    }
}
