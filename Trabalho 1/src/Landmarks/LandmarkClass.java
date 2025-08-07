package Landmarks;

import DataStructures.Array;
import DataStructures.ArrayClass;
import DataStructures.Iterator;
import Group.Group;
import People.Person;

public class LandmarkClass implements Landmark {
    private final String name;
    private final int capacity;
    private final Array<Group> groups;
    private final Array<Person> people; //lighter than a queue

    public LandmarkClass(int capacity, String name) {
        this.name = name;
        this.capacity = capacity;
        this.people = new ArrayClass<>();
        this.groups = new ArrayClass<>();
    }

    public String getName() {
        return name;
    }

    public void addUser(Person person) {
        people.insertLast(person);
    }

    public int getCapacity() {
        return capacity;
    }

    public int getOccupation() {
        return people.size();
    }

    public int getNumGroups() {
        return groups.size();
    }

    public boolean isFull() {
        return people.size() == capacity;
    }

    public boolean isEmpty() {
        return people.size() == 0;
    }

    public void removeUser(Person person) {
        if (people.size() == 1)
            people.removeLast();
        else
            people.removeAt(people.searchIndexOf(person));
    }

    public void addGroup(Group group) {
        groups.insertLast(group);
    }

    public void removeGroup(Group group) {
        groups.removeAt(groups.searchIndexOf(group));
    }

    public Iterator<Group> groupIterator() {
        return groups.iterator();
    }
}