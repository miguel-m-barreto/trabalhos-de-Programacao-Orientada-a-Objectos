package Landmarks;

import DataStructures.Iterator;
import Group.Group;
import People.Person;

public interface Landmark {
    String getName();

    void addUser(Person person);

    void removeUser(Person person);

    int getCapacity();

    int getOccupation();

    int getNumGroups();

    boolean isFull();

    boolean isEmpty();

    void addGroup(Group group);

    void removeGroup(Group group);

    Iterator<Group> groupIterator();
}