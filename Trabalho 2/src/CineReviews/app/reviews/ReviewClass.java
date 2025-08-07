package app.reviews;

import app.people.Person;
import app.shows.Show;

public class ReviewClass implements Review {
    private final Person author;
    private final String comment;
    private final Rating rating;
    private final Show show;

    public ReviewClass(Person author, Show show, String comment, String rating) {
        this.author = author;
        this.comment = comment;
        this.rating = Rating.toRating(rating);
        this.show = show;
    }

    @Override
    public String getComment() {
        return comment;
    }

    @Override
    public Rating getRating() {
        return rating;
    }

    @Override
    public Person getAuthor() {
        return author;
    }

    @Override
    public Show getShow() {
        return show;
    }
}
