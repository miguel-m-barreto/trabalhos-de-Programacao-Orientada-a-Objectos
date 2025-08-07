package app.people.admins;

import app.people.Person;
import app.shows.Show;

public interface AdminUser extends Person {
    /**
     * @return the password of the admin
     */
    String getPassword();

    /**
     * @return the number of shows uploaded by the admin
     */
    int getUploadedShowsNum();

    /**
     * Adds a show to the uploaded shows of the admin
     *
     * @param show the show to be uploaded
     */
    void uploadShow(Show show);
}
