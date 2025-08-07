package app.comparators;

import app.shows.Show;

import java.util.Comparator;

public class ShowsComparator implements Comparator<Show> {

    public int compare(Show o1, Show o2) {

        int yearCompare = Integer.compare(o1.getYearOfRelease(), o2.getYearOfRelease());

        if (yearCompare != 0) {
            // If the years are different, return the comparison result
            // we want to sort by descending order
            // so we return the negative of the comparison result
            return yearCompare * (-1);
        }

        // If the years are the same, return the comparison result of the titles
        return o1.getTitle().compareTo(o2.getTitle());
    }

}
