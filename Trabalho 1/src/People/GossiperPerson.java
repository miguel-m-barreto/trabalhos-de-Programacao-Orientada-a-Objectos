package People;

import DataStructures.Iterator;
import DataStructures.QueueClass;
import Gossips.Gossip;

public class GossiperPerson extends AbstractPerson {

    public GossiperPerson(String name) {
        super(name);
        gossips = new QueueClass<>();
    }

    public Iterator<Gossip> gossipIterator() {
        return gossips.iterator();
    }
}
