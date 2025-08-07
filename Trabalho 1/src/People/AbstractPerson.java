package People;

import DataStructures.Array;
import DataStructures.Queue;
import DataStructures.QueueClass;
import Gossips.Gossip;
import Group.Group;
import Group.GroupClass;
import Landmarks.Landmark;
import Landmarks.LandmarkClass;

public abstract class AbstractPerson implements Person {
    private final String name;
    protected Queue<Gossip> gossips;
    protected Landmark location;
    protected Group group;

    public AbstractPerson(String name) {
        this.gossips = new QueueClass<>();
        this.name = name;
        this.location = new LandmarkClass(1, "home");
        this.group = new GroupClass(this, location);
    }

    public String getName() {
        return name;
    }

    public Landmark getLocation() {
        return location;
    }

    public void setLocation(Landmark landmark) {
        location = landmark;
        landmark.addUser(this);
    }

    public void goHome() {
        location = new LandmarkClass(1, "home");
        group = new GroupClass(this, location);
    }

    public Group getGroup() {
        return group;
    }

    public void setGroup(Group newGroup) {
        this.group = newGroup;
    }

    public boolean isGossipsEmpty() {
        return getNumGossips() <= 0;
    }

    public int getNumGossips() {
        return gossips.getSize();
    }

    public Gossip addGossip(Gossip gossip) {
        gossips.enqueue(gossip);

        gossip.sharedTo(this);
        return gossip;
    }

    public Gossip dequeue() {
        return gossips.dequeue();
    }

    public Gossip share() {
        Gossip gossip = gossips.getFront();

        incrementHead();

        return gossip;
    }

    public void incrementHead() {
        gossips.incrementHead();
    }

    public void decreaseHead() {
        gossips.decreaseHead();
    }
    public boolean hasGossip(Gossip gossip) {
        return gossips.searchIndexOf(gossip) >= 0;
    }
}
