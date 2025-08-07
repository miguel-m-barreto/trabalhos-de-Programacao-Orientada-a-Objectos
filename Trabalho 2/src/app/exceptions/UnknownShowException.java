package app.exceptions;

public class UnknownShowException extends Throwable {
    public static final String message = "does not exist!";

    public UnknownShowException() {
        super(message);
    }
}
