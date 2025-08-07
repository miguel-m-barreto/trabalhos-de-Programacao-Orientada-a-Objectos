package Gossips;

import DataStructures.Array;
import DataStructures.ArrayClass;
import DataStructures.Iterator;
import People.Person;

public class GossipClass implements Gossip {
    private final Person creator;
    private final String gossipMsg;
    private final int targetNum;
    private final Array<Person> targets;
    public Array<Person> knownBy;
    private int shares;

    public GossipClass(Person creator, int targetNum, Array<Person> targets, String gossipMsg) {
        this.creator = creator;
        this.targetNum = targetNum;
        this.targets = targets;
        this.gossipMsg = gossipMsg;
        this.shares = 0;
        this.knownBy = new ArrayClass<>();
    }

    public Person getCreator() {
        return creator;
    }

    public String getGossip() {
        return gossipMsg;
    }

    public int getTargetNum() {
        return targetNum;
    }

    public void shared() {
        shares++;
    }

    public int getShareNum() {
        return shares;
    }

    public Iterator<Person> getTargetsIt() {
        return targets.iterator();
    }


    public void sharedTo(Person person) {
        if (!isknownBy(person))
            knownBy.insertLast(person);
    }

    public int getKnownBySize() {
        return knownBy.size();
    }

    public Array<Person> getTargets() {
        return targets;
    }

    public boolean isknownBy(Person person) {
        return knownBy.searchIndexOf(person) >= 0;
    }

    public void forgottenBy(Person person) {
        knownBy.removeAt(knownBy.searchIndexOf(person));
    }


}
