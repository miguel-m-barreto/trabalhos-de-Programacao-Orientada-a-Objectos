package app.exceptions;

public class BioAlreadyExistsException extends Exception {
    public static final String message = "is already available";

    public BioAlreadyExistsException() {
        super(message);
    }
}
