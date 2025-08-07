package app.exceptions;

public class InvalidTypeException extends Exception {
    public static final String message = "Unknown user type!";

    public InvalidTypeException() {
        super(message);
    }
}
