package Group;

import DataStructures.Array;
import DataStructures.ArrayClass;
import DataStructures.Iterator;
import Gossips.Gossip;
import Landmarks.Landmark;
import People.ForgetfulPerson;
import People.Person;

public class GroupClass implements Group {
    private final Array<Person> people;
    private final Landmark location;

    public GroupClass(Person person, Landmark landmark) {
        this.location = landmark;

        this.people = new ArrayClass<>();
        this.people.insertLast(person);
    }

    public boolean isEmpty() {
        return people.size() <= 0;
    }

    public void addUser(Person person) {
        people.insertLast(person);
    }

    public void removeUser(Person person) {
        if (people.size() == 1) people.removeLast();
        else people.removeAt(people.searchIndexOf(person));
    }

    public int getPeopleNum() {
        return people.size();
    }

    public void spreadGossip(Person person, Gossip gossip) {
        for (int i = 0; i < getPeopleNum(); i++) {
            Person teller = getPerson(i);
            if (!(teller instanceof ForgetfulPerson)) {
                if (!(teller.equals(person)) && !teller.hasGossip(gossip)) {
                    teller.addGossip(gossip);
                }
            } else {
                ForgetfulPerson aux = (ForgetfulPerson) getPerson(i);
                if (aux.hasGossip(gossip)) {
                    if (person.getName().equals(aux.getName()))
                        aux.dequeueAt(gossip);
                } else {
                    aux.addGossip(gossip);
                }
            }
        }

        gossip.shared();
    }

    public Person getPerson(int index) {
        return people.get(index);
    }

    public Array<Person> getPeopleArray() {
        return people;
    }

    public Iterator<Person> peopleIterator() {
        return people.iterator();
    }
}
