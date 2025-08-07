package Gossips;

import DataStructures.Array;
import DataStructures.Iterator;
import People.Person;

public interface Gossip {
    void sharedTo(Person person);

    void forgottenBy(Person person);

    void shared();
    /**
     * Returns the person who created the gossip
     * @return creator
     */

    int getTargetNum();

    int getKnownBySize();

    int getShareNum();

    Person getCreator();

    String getGossip();


    Array<Person> getTargets();

    Iterator<Person> getTargetsIt();
}
