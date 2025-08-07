package app.exceptions;

public class ShowsNotFoundException extends Exception {
    public static final String message = "No show was found within the criteria.";

    public ShowsNotFoundException() {
        super(message);
    }
}
