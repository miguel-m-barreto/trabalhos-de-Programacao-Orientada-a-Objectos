package People;

import DataStructures.Iterator;
import DataStructures.Queue;
import DataStructures.QueueClass;
import Gossips.Gossip;

public class SealedPerson extends AbstractPerson {
    public Queue<Gossip> gossipsOwn;

    public SealedPerson(String name) {
        super(name);
        gossips = new QueueClass<>();
        gossipsOwn = new QueueClass<>();
    }

    private void isOwnAux(Gossip gossip) {
        Iterator<Person> it = gossip.getTargetsIt();
        boolean enqueued = false;
        while (it.hasNext() && !enqueued) {
            Person temp = it.next();
            if (temp.getName().equalsIgnoreCase(this.getName())) {
                gossipsOwn.enqueue(gossip);
                enqueued = true;
            }
        }
    }

    public Gossip addGossip(Gossip gossip) {
        gossips.enqueue(gossip);
        isOwnAux(gossip);
        gossip.sharedTo(this);
        return gossip;
    }

    public int getNumOwnGossips() {
        return gossipsOwn.getSize();
    }

    public boolean hasSharable() {
        return getNumOwnGossips() > 0;
    }

    public Gossip dequeue() {
        return gossipsOwn.dequeue();
    }

    public void incrementHead() {
        gossips.incrementHead();
        gossipsOwn.incrementHead();
    }

    public Gossip share() {
        Gossip gossip = gossipsOwn.getFront();

        int index = gossips.searchIndexOf(gossip);
        gossips.setIndex(index);

        incrementHead();

       group.spreadGossip(this, gossip);

        return gossip;
    }

    public Iterator<Gossip> gossipIterator() {
        return gossips.iterator();
    }
}
