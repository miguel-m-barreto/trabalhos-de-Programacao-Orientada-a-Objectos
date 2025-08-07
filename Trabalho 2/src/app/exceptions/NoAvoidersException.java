package app.exceptions;

public class NoAvoidersException extends Throwable {
    private static final String MESSAGE = "It is a small world!";

    public NoAvoidersException() {
        super(MESSAGE);
    }
}
