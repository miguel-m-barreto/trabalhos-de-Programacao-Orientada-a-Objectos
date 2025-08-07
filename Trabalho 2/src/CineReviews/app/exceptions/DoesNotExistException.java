package app.exceptions;

public class DoesNotExistException extends Throwable {
    public static final String message = "does not exist!";

    public DoesNotExistException() {
        super(message);
    }
}
