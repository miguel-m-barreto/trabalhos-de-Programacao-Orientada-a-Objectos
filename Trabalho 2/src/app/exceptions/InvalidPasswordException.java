package app.exceptions;

public class InvalidPasswordException extends Throwable {
    public static final String message = "Invalid authentication!";

    public InvalidPasswordException() {
        super(message);
    }
}
