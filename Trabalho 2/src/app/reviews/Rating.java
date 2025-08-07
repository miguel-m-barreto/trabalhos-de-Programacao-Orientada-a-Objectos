package app.reviews;

public enum Rating {
    TERRIBLE(1), POOR(2), AVERAGE(3), GOOD(4), EXCELLENT(5);

    private final int value;

    Rating(int value) {
        this.value = value;
    }

    public static Rating toRating(String rating) {
        switch (rating.toUpperCase()) {
            case "TERRIBLE":
                return TERRIBLE;
            case "POOR":
                return POOR;
            case "AVERAGE":
                return AVERAGE;
            case "GOOD":
                return GOOD;
            case "EXCELLENT":
                return EXCELLENT;
            default:
                return null;
        }
    }

    public int getValue() {
        return value;
    }
}
