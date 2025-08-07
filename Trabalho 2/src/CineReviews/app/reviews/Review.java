package app.reviews;

import app.people.Person;
import app.shows.Show;

public interface Review {
    String getComment();

    Rating getRating();

    Person getAuthor();

    Show getShow();
}
