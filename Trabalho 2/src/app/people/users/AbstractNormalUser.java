package app.people.users;

import app.people.AbstractPerson;
import app.reviews.Review;
import app.shows.Show;

import java.util.SortedMap;
import java.util.TreeMap;

public abstract class AbstractNormalUser extends AbstractPerson implements NormalUser {
    protected SortedMap<String, Review> reviews;

    public AbstractNormalUser(String name) {
        super(name);
        reviews = new TreeMap<>();
    }

    @Override
    public int getReviewsNum() {
        return reviews.size();
    }

    @Override
    public void addReview(Review review) {
        reviews.put(review.getShow().getTitle(), review);
    }

    @Override
    public boolean alreadyReviewed(Show show) {
        return reviews.containsKey(show.getTitle());
    }
}
