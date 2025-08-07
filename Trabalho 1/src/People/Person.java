package People;

import DataStructures.Iterator;
import Gossips.Gossip;
import Group.Group;
import Landmarks.Landmark;

public interface Person {
    String getName();

    Gossip addGossip(Gossip gossip);

    Gossip share();

    boolean hasGossip(Gossip gossip);

    boolean isGossipsEmpty ();

    void goHome();

    Landmark getLocation();

    void setLocation(Landmark landmark);

    void decreaseHead();

    Gossip dequeue();

    void incrementHead();

    int getNumGossips();

    Group getGroup();

    void setGroup(Group newGroup);

    Iterator<Gossip> gossipIterator();
}
