package app.exceptions;

public class NoCollaborationsException extends Throwable {
    private static final String MESSAGE = "No collaborations yet!";

    public NoCollaborationsException() {
        super(MESSAGE);
    }
}
