import DataStructures.Array;
import DataStructures.Iterator;
import Gossips.Gossip;
import Group.Group;
import Landmarks.Landmark;
import People.Person;

public interface App {
    void addForgetFulPerson(int maxGossips, String name);

    void addGossiperPerson(String name);

    void addSealedPerson(String name);

    void addLandmark(int capacity, String name);

    void goToLandmark(String nameP, String nameL);

    void goHome(String name);

    Landmark joinGroup(String name, String personToMove);

    void isolate(String name);

    void startGossip(String name, int targetNum, Array<Person> targets, String msg);

    boolean hasLandmark(String name);

    boolean hasUser(String name);

    boolean hasGossip(String creator, int targetNum, Array<Person> targets, String msg);

    boolean isLandmarksEmpty();

    boolean isPeopleListEmpty();

    boolean isLandmarkFull(String name);

    boolean groupsEmpty(String landmark);

    boolean alreadyGrouped(String person1, String person2);

    boolean isSealed(String name);

    boolean sealedHasSharable(String nameP);

    boolean isGossipListEmpty ();

    int getNumGroups(String landmark);

    int groupSize(String nameP);

    int getNumGossips(String name);

    Array<Gossip> shareGossip(String name);

    Iterator<Gossip> getHottestArray ();

    Landmark getUserLocation(String name);

    Gossip getHottest();

    Person getUser(String name);

    Iterator<Landmark> landmarkIterator();

    Iterator<Person> peopleIterator();

    Iterator<Person> peopleIteratorGroup(String name);

    Iterator<Group> groupIterator(String landmark);

    Iterator<Gossip> getGossipsAbout(String name);

    Iterator<Gossip> gossipsKnowByIt(String name);


}
