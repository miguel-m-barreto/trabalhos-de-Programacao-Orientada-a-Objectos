package app.people;

public abstract class AbstractPerson implements Person {
    protected final String name;

    public AbstractPerson(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }
}
