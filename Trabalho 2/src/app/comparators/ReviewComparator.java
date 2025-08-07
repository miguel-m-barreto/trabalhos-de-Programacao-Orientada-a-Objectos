package app.comparators;

import app.people.users.AudienceClass;
import app.people.users.CriticClass;
import app.reviews.Review;

import java.util.Comparator;

public class ReviewComparator implements Comparator<Review> {

    /**
     * print the reviews showing first the critics
     * and then the audience members, sorted from the highest to the lowest score and then alphabetically by username.
     */
    public int compare(Review o1, Review o2) {
        int typeCompare = typeCompare(o1, o2);
        if (typeCompare != 0) {
            return typeCompare;
        }

        int ratingCompare = Integer.compare(o1.getRating().ordinal(), o2.getRating().ordinal());
        if (ratingCompare != 0) {
            return ratingCompare * (-1);
        }

        return o1.getAuthor().getName().compareTo(o2.getAuthor().getName());
    }


    public int typeCompare(Review o1, Review o2) {
        if (o1.getAuthor() instanceof CriticClass && o2.getAuthor() instanceof AudienceClass) {
            return -1;
        } else if (o1.getAuthor() instanceof AudienceClass && o2.getAuthor() instanceof CriticClass) {
            return 1;
        } else {
            return 0;
        }
    }
}