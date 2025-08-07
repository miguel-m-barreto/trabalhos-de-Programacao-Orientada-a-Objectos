package app.people.admins;

import app.people.AbstractPerson;
import app.shows.Show;

import java.util.HashMap;
import java.util.Map;

public class AdminUserClass extends AbstractPerson implements AdminUser {
    private final Map<String, Show> uploadedShows;
    private final String password;

    public AdminUserClass(String name, String password) {
        super(name);
        uploadedShows = new HashMap<>();
        this.password = password;
    }

    @Override
    public int getUploadedShowsNum() {
        return uploadedShows.size();
    }

    @Override
    public void uploadShow(Show show) {
        uploadedShows.put(show.getTitle(), show);
    }

    @Override
    public String getPassword() {
        return password;
    }
}
