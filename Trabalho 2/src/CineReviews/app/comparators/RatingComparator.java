package app.comparators;

import app.shows.Show;

import java.util.Comparator;

public class RatingComparator implements Comparator<Show> {
    public int compare(Show o1, Show o2) {
        //Compare ratings
        if (o1.getMeanRating() > o2.getMeanRating()) {
            return -1;
        } else if (o1.getMeanRating() < o2.getMeanRating()) {
            return 1;
        }

        // If ratings are the same, return the comparison result of the titles
        return o1.getTitle().compareTo(o2.getTitle());
    }
}
