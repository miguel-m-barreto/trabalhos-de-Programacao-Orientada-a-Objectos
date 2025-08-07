import DataStructures.*;
import Gossips.Gossip;
import Gossips.GossipClass;
import Group.Group;
import Group.GroupClass;
import Landmarks.Landmark;
import Landmarks.LandmarkClass;
import People.ForgetfulPerson;
import People.GossiperPerson;
import People.Person;
import People.SealedPerson;

public class AppClass implements App {
    private final Queue<Person> people;
    private final Queue<Landmark> landmarks;
    private final Array<Gossip> allGossips;

    public Gossip hottest;

    public AppClass() {
        people = new QueueClass<>();
        landmarks = new QueueClass<>();
        allGossips = new ArrayClass<>();
        hottest = null;
    }

    public void addForgetFulPerson(int maxGossips, String name) {
        people.enqueue(new ForgetfulPerson(maxGossips, name));
    }

    public void addGossiperPerson(String name) {
        people.enqueue(new GossiperPerson(name));
    }

    public void addSealedPerson(String name) {
        people.enqueue(new SealedPerson(name));
    }

    public void addLandmark(int capacity, String name) {
        landmarks.enqueue(new LandmarkClass(capacity, name));
    }

    public void goToLandmark(String nameP, String nameL) {
        Person person = getUser(nameP);
        Landmark location = getLandmark(nameL);

        if (!person.getLocation().getName().equals("home")) {
            person.getLocation().removeUser(person);
            removeFromGroupAUX(person);
        }

        person.setLocation(location);
        person.setGroup(new GroupClass(person, location));

        location.addGroup(person.getGroup());
    }

    public void removeFromGroupAUX(Person person) {
        Group group = person.getGroup();
        group.removeUser(person);

        if (group.isEmpty()) {
            person.getLocation().removeGroup(group);
        }
    }

    public Landmark joinGroup(String personToMove, String name) {
        if (getUser(personToMove) instanceof ForgetfulPerson) {
            // if (getUser(name).getNumGossips() > 1/*getUser(name).getNumGossips() == ((ForgetfulPerson) getUser(name)).getMAX_GOSSIPS()*/)
            getUser(personToMove).decreaseHead();
        }

        Person personWithGroup = getUser(name);
        Person person = getUser(personToMove);

        removeFromGroupAUX(person);
        person.setGroup(personWithGroup.getGroup());

        personWithGroup.getGroup().addUser(person);

        return person.getLocation();
    }

    public void goHome(String name) {
        Person person = getUser(name);

        if (!person.getLocation().getName().equals("home")) {
            person.getLocation().removeUser(person);
            removeFromGroupAUX(person);
        }

        getUser(name).goHome();
    }

    public void isolate(String name) {
        Person user = getUser(name);
        removeFromGroupAUX(user);

        user.setGroup(new GroupClass(user, user.getLocation()));
        user.getLocation().addGroup(user.getGroup());
    }

    public void startGossip(String name, int targetNum, Array<Person> targets, String msg) {
        Person person = getUser(name);

        if (person instanceof ForgetfulPerson) {
            if (person.getNumGossips() == ((ForgetfulPerson) person).getMAX_GOSSIPS()) {
                Gossip oldGossip = ((ForgetfulPerson) person).dequeue();
                if (oldGossip.getKnownBySize() < 1) {
                    if (hottest == oldGossip) hottest = null;
                    allGossips.removeAt(allGossips.searchIndexOf(oldGossip));
                }


            }

        }

        allGossips.insertLast(person.addGossip(new GossipClass(person, targetNum, targets, msg)));
    }

    public Array<Gossip> shareGossip(String name) {
        Array<Gossip> gossipArray = new ArrayClass<>();
        Person person = getUser(name);
        Group group = person.getGroup();

        if (person instanceof GossiperPerson) {
            int spreadNum = 0;
            while (spreadNum < 3 && spreadNum < person.getNumGossips()) {
                Gossip gossip = person.share();
                group.spreadGossip(person, gossip);
                gossipArray.insertLast(gossip);
                spreadNum++;
                if (hottest == null || gossip.getShareNum() > hottest.getShareNum()) {
                    hottest = gossip;
                }
            }
        } else {
            Gossip gossip = person.share();

            group.spreadGossip(person, gossip);

            gossipArray.insertLast(gossip);

            if (hottest == null || gossip.getShareNum() > hottest.getShareNum()) {
                hottest = gossip;
            }
        }


        return gossipArray;
    }


    public boolean alreadyGrouped(String person1, String person2) {
        return getUser(person1).getGroup().equals(getUser(person2).getGroup());
    }

    public boolean isLandmarksEmpty() {
        return landmarks.getSize() <= 0;
    }

    public boolean hasLandmark(String name) {
        return getLandmark(name) != null;
    }

    public boolean isPeopleListEmpty() {
        return people.getSize() <= 0;
    }

    public boolean hasUser(String name) {
        return getUser(name) != null;
    }

    public boolean hasGossip(String creator, int targetNum, Array<Person> targets, String msg) {
        return getGossip(new GossipClass(getUser(creator), targetNum, targets, msg)) != null;
    }

    public boolean groupsEmpty(String landmark) {
        Landmark location = getLandmark(landmark);
        return location.isEmpty();
    }

    public boolean isLandmarkFull(String name) {
        return getLandmark(name).isFull();
    }

    public boolean isSealed(String name) {
        return getUser(name) instanceof SealedPerson;
    }

    public boolean sealedHasSharable(String nameP) {
        SealedPerson person = (SealedPerson) getUser(nameP);

        return person.hasSharable();
    }

    public int getNumGroups(String name) {
        return getLandmark(name).getNumGroups();
    }

    public int groupSize(String nameP) {
        return getUser(nameP).getGroup().getPeopleNum();
    }

    public int getNumGossips(String name) {
        return getUser(name).getNumGossips();
    }

    public Landmark getUserLocation(String name) {
        return getUser(name).getLocation();
    }

    private Landmark getLandmark(String name) {
        for (int i = 0; i < landmarks.getSize(); i++)
            if (landmarks.get(i).getName().equals(name)) return landmarks.get(i);
        return null;
    }

    public Person getUser(String name) {
        for (int i = 0; i < people.getSize(); i++)
            if (people.get(i).getName().equalsIgnoreCase(name)) return people.get(i);
        return null;
    }

    protected boolean targetsEqual(Array<Person> targets1, Array<Person> targets2) {
        for (int i = 0; i < targets1.size(); i++)
            for (int j = 0; j < targets2.size(); j++)
                if (targets1.get(i).getName().equals(targets2.get(j).getName())) return true;

        return false;
    }

    protected boolean gossipPersonHandleAux(Gossip newGossip, Gossip gossip) {
        if (gossip.getTargetNum() != newGossip.getTargetNum()) return false;
        else if (!newGossip.getCreator().getName().equals(gossip.getCreator().getName())) return false;
        else return targetsEqual(newGossip.getTargets(), gossip.getTargets());
    }

    protected Gossip getGossip(Gossip gossip) {
        for (int i = 0; i < allGossips.size(); i++)
            if (gossip.getGossip().equals(allGossips.get(i).getGossip()) && gossipPersonHandleAux(gossip, allGossips.get(i)))
                return allGossips.get(i);
        return null;
    }

    public Iterator<Landmark> landmarkIterator() {
        return landmarks.iterator();
    }

    public Iterator<Person> peopleIterator() {
        return people.iterator();
    }

    public Iterator<Group> groupIterator(String landmark) {
        return getLandmark(landmark).groupIterator();
    }

    public Iterator<Person> peopleIteratorGroup(String name) {
        return getUser(name).getGroup().peopleIterator();
    }

    public Iterator<Gossip> getGossipsAbout(String name) {
        Iterator<Gossip> gossipIt = gossipsIterator();
        Person person = getUser(name);
        Array<Gossip> gossipsAbout = new ArrayClass<>();

        while (gossipIt.hasNext()) {
            Gossip gossip = gossipIt.next();
            if (gossip.getTargets().searchIndexOf(person) >= 0) gossipsAbout.insertLast(gossip);
        }

        return gossipsAbout.iterator();
    }

    public Iterator<Gossip> gossipsIterator() {
        return allGossips.iterator();
    }

    public Iterator<Gossip> gossipsKnowByIt(String name) {
        return getUser(name).gossipIterator();
    }

    public boolean isGossipListEmpty() {
        return allGossips.size() <= 0;
    }

    public Gossip getHottest() {
        return hottest;
    }

    public Iterator<Gossip> getHottestArray() {
        Array<Gossip> hottestGossips = new ArrayClass<>();

        for (int i = 0; i < allGossips.size(); i++) {
            if (allGossips.get(i).getShareNum() > hottest.getShareNum() || hottest == null) {
                hottestGossips = new ArrayClass<>();
                hottestGossips.insertLast(allGossips.get(i));
            } else if (allGossips.get(i).getShareNum() == hottest.getShareNum()) {
                hottestGossips.insertLast(allGossips.get(i));
            }
        }

        return hottestGossips.iterator();
    }
}
