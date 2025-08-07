package app.exceptions;

public class AlreadyReviewedException extends Throwable {
    private static final String message = "has already reviewed";

    public AlreadyReviewedException() {
        super(message);
    }
}
