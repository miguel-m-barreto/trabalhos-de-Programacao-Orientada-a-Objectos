package app.exceptions;

public class AdminReviewException extends Throwable {
    public static final String message = "cannot review shows!";

    public AdminReviewException() {
        super(message);
    }
}
