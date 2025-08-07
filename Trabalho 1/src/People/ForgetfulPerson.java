package People;

import DataStructures.Iterator;
import DataStructures.QueueClassCircular;
import Gossips.Gossip;

public class ForgetfulPerson extends AbstractPerson {
    private final int MAX_GOSSIPS;

    public ForgetfulPerson(int maxGossips, String name) {
        super(name);
        MAX_GOSSIPS = maxGossips;
        gossips = new QueueClassCircular<>(MAX_GOSSIPS);
    }

    public int getMAX_GOSSIPS() {
        return MAX_GOSSIPS;
    }

    public Gossip share() {
        Gossip gossip = gossips.dequeue();

        return gossip;
    }

    public Gossip dequeue() {
        Gossip gossip = gossips.dequeue();
        gossip.forgottenBy(this);
        return gossip;
    }

    public Gossip addGossip(Gossip gossip) {
        gossips.enqueue(gossip);
        gossip.sharedTo(this);
        return gossip;
    }

    public Iterator<Gossip> gossipIterator() {
        return gossips.iterator();
    }

    public void dequeueAt(Gossip gossip) {
        gossips.dequeueAt(gossips.searchIndexOf(gossip));
    }
}
