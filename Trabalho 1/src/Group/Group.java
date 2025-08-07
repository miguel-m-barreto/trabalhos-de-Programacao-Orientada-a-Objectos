package Group;

import DataStructures.Array;
import DataStructures.Iterator;
import Gossips.Gossip;
import People.Person;

public interface Group {
    boolean isEmpty();

    void addUser(Person person);

    void removeUser(Person person);
    void spreadGossip(Person person, Gossip gossip);

    int getPeopleNum();

    Person getPerson(int index);

    Array<Person> getPeopleArray();

    Iterator<Person> peopleIterator();
}
