package app.exceptions;

public class AlreadyExistsException extends Exception {
    public static final String message = "already exists!";

    public AlreadyExistsException() {
        super(message);
    }
}
