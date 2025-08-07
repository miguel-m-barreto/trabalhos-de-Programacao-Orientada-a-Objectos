import DataStructures.Array;
import DataStructures.ArrayClass;
import DataStructures.Iterator;
import Gossips.Gossip;
import Group.Group;
import Landmarks.Landmark;
import People.Person;

import java.util.Scanner;

public class Main {
    //Commands
    public static final String ADD_LANDMARK = "LANDMARK";
    public static final String ADD_FORGETFUL = "FORGETFUL";
    public static final String ADD_GOSSIPER = "GOSSIPER";
    public static final String ADD_SEALED = "SEALED";
    public static final String ADD_PERSON_TO_GROUP = "JOIN";
    public static final String LIST_LANDMARK = "LANDMARKS";
    public static final String LIST_PEOPLE = "PEOPLE";
    public static final String MOVE_PERSON = "GO";
    public static final String LIST_GROUPS = "GROUPS";
    public static final String ISOLATE = "ISOLATE";
    public static final String NEW_GOSSIP = "START";
    public static final String SHARE_GOSSIP = "GOSSIP";
    public static final String LIST_GOSSIP_TARGETED = "SECRETS";
    public static final String LIST_KNOWN_GOSSIPS = "INFOTAINMENT";
    public static final String TOP_SHARED_GOSSIP = "HOTTEST";
    public static final String HELP = "HELP";
    public static final String EXIT = "EXIT";

    //Output
    public static final String COMMAND_ERROR = "Unknown command. Type help to see available commands.";
    public static final String EXIT_MSG = "Bye!";
    public static final String LANDMARK_INVALID_CAP = "Invalid landmark capacity";
    public static final String LANDMARK_INVALID_NAME = "Cannot create a landmark called home. You know, there is no place like home!";
    public static final String EXISTS = "already exists!";
    public static final String DOES_NOT_EXIST = "does not exist!";
    public static final String ADDED = "added.";
    public static final String LANDMARKS_EMPTY = "This community does not have any landmarks yet!";
    public static final String INVALID_GOSSIP_CAP = "Invalid gossips capacity";
    public static final String APP_EMPTY = "This community does not have any people yet!";
    public static final String UNKNOWN_PLACE = "Unknown place";
    public static final String AT_PLACE = "already there";
    public static final String AT_HOME = "at home";
    public static final String HOME = "home";
    public static final String TOO_CROWDED = "too crowded";
    public static final String NEEDS_OTHER = "needs company from someone else!";
    public static final String HOME_SURVEILLANCE = "You must understand we have no surveillance tech at home! Privacy is our top concern!";
    public static final String GOSSIP_STRING = "Have you heard about";
    public static final String ALONE_TO_GOSSIP = "has nobody to gossip with right now!";
    public static final String NO_SHARABLE_SEALED = "does not want to gossip right now!";
    public static final String DUPLICATE = "Duplicate gossip!";
    public static final String INFO_PERSON = "Here is what we know about";
    public static final String SHARED_NEWS = "some hot news!";
    public static final String GOSSIP_LIST_EMPTY = "No gossips we are aware of!";
    public static final String NO_HOTTEST = "No gossips were shared, yet!";
    public static final String HOTTEST = "The hottest gossips were shared";

    // COMMAND INFO
    public static final String HELP_COMMAND = "landmark - adds a new landmark to the community" + "\nlandmarks - displays the list of landmarks in the community" + "\nforgetful - adds a forgetful person to the community" + "\ngossiper - adds a gossiper person to the community" + "\nsealed - adds a sealed lips person to the community" + "\npeople - lists all the persons in the community" + "\ngo - moves a person to a landmark, or home" + "\njoin - joins a person to a group" + "\ngroups - lists the groups composition in a landmark" + "\nisolate - makes a person leave the current group, but not the landmark the person is currently on" + "\nstart - starts a new gossip" + "\ngossip - share a gossip within the current group in the current landmark" + "\nsecrets - lists the gossip about a particular person" + "\ninfotainment - lists the gossips a particular person is aware of" + "\nhottest - lists the most shared gossip" + "\nhelp - shows the available commands" + "\nexit - terminates the execution of the program";

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        App gossipApp = new AppClass();
        String comm = getCommand(in);

        while (!comm.equals(EXIT)) {
            switch (comm) {
                case HELP:
                    System.out.println(HELP_COMMAND);
                    break;
                case ADD_LANDMARK:
                    addLandmark(in, gossipApp);
                    break;
                case LIST_LANDMARK:
                    listLandmarks(gossipApp);
                    break;
                case ADD_FORGETFUL:
                    addForgetful(in, gossipApp);
                    break;
                case ADD_GOSSIPER:
                    addGossiper(in, gossipApp);
                    break;
                case ADD_SEALED:
                    addSealed(in, gossipApp);
                    break;
                case LIST_PEOPLE:
                    listPeople(gossipApp);
                    break;
                case MOVE_PERSON:
                    movePerson(in, gossipApp);
                    break;
                case ADD_PERSON_TO_GROUP:
                    addToGroup(in, gossipApp);
                    break;
                case LIST_GROUPS:
                    listGroups(in, gossipApp);
                    break;
                case ISOLATE:
                    isolate(in, gossipApp);
                    break;
                case NEW_GOSSIP:
                    newGossip(in, gossipApp);
                    break;
                case SHARE_GOSSIP:
                    shareGossip(in, gossipApp);
                    break;
                case LIST_GOSSIP_TARGETED:
                    listGossipsTargeted(in, gossipApp);
                    break;
                case LIST_KNOWN_GOSSIPS:
                    listKnownGossips(in, gossipApp);
                    break;
                case TOP_SHARED_GOSSIP:
                    hottest(gossipApp);
                    break;
                default:
                    System.out.println(COMMAND_ERROR);
                    break;
            }
            comm = getCommand(in);
        }
        System.out.println(EXIT_MSG);
        //System.out.println();
        in.close();
    }

    private static String getCommand(Scanner in) {
        String input;

        input = in.next().toUpperCase();
        return input;
    }

    private static void addLandmark(Scanner in, App gossipApp) {
        int cap = in.nextInt();
        String name = in.nextLine().trim();

        if (cap <= 0) System.out.printf("%s %d!\n", LANDMARK_INVALID_CAP, cap);
        else if (name.equals(HOME)) System.out.println(LANDMARK_INVALID_NAME);
        else if (gossipApp.hasLandmark(name)) System.out.printf("Landmark %s %s\n", name, EXISTS);
        else {
            gossipApp.addLandmark(cap, name);
            System.out.printf("%s %s\n", name, ADDED);
        }
    }

    private static void listLandmarks(App gossipApp) {
        if (gossipApp.isLandmarksEmpty()) System.out.println(LANDMARKS_EMPTY);
        else {
            Iterator<Landmark> it = gossipApp.landmarkIterator();
            while (it.hasNext()) {
                Landmark next = it.next();
                System.out.printf("%s: %d %s.\n", next.getName(), next.getCapacity(), next.getOccupation());
            }
        }
    }

    private static void addForgetful(Scanner in, App gossipApp) {
        int maxGossips = in.nextInt();
        String name = in.nextLine().trim();

        if (maxGossips <= 0) System.out.printf("%s %d!\n", INVALID_GOSSIP_CAP, maxGossips);
        else if (gossipApp.hasUser(name)) System.out.printf("%s %s\n", name, EXISTS);
        else {
            gossipApp.addForgetFulPerson(maxGossips, name);
            System.out.printf("%s can only remember up to %d gossips.\n", name, maxGossips);
        }
    }

    private static void addGossiper(Scanner in, App gossipApp) {
        String name = in.nextLine().trim();

        if (gossipApp.hasUser(name)) System.out.printf("%s %s\n", name, EXISTS);
        else {
            gossipApp.addGossiperPerson(name);
            System.out.printf("%s is a gossiper.\n", name);
        }
    }

    private static void addSealed(Scanner in, App gossipApp) {
        String name = in.nextLine().trim();

        if (gossipApp.hasUser(name)) System.out.printf("%s %s\n", name, EXISTS);
        else {
            gossipApp.addSealedPerson(name);
            System.out.printf("%s lips are sealed.\n", name);
        }
    }

    private static void listPeople(App gossipApp) {
        if (gossipApp.isPeopleListEmpty()) System.out.println(APP_EMPTY);
        else {
            Iterator<Person> it = gossipApp.peopleIterator();
            while (it.hasNext()) {
                Person next = it.next();

                System.out.printf("%s at %s knows %s gossips.\n", next.getName(), next.getLocation().getName(), next.getNumGossips());
            }
        }
    }

    private static void movePerson(Scanner in, App gossipApp) {
        String nameP = in.nextLine().trim();
        String nameL = in.nextLine().trim();

        if (gossipApp.isPeopleListEmpty() || !gossipApp.hasUser(nameP))
            System.out.println(nameP + " " + DOES_NOT_EXIST);
        else if (nameL.equals(HOME) || gossipApp.isLandmarksEmpty() || !gossipApp.hasLandmark(nameL))
            System.out.println(UNKNOWN_PLACE + " " + nameL + "!");
        else if (gossipApp.getUserLocation(nameP).getName().equalsIgnoreCase(nameL))
            System.out.printf("What do you mean go to %s? %s is %s!\n", nameP, nameL, AT_PLACE);
        else if (gossipApp.isLandmarkFull(nameL)) {
            gossipApp.goHome(nameP);
            System.out.printf("%s is %s! %s went home.\n", nameL, TOO_CROWDED, nameP);
        } else {
            gossipApp.goToLandmark(nameP, nameL);
            System.out.printf("%s is now at %s.\n", nameP, nameL);
        }
    }

    private static void addToGroup(Scanner in, App gossipApp) {
        String nameToMove = in.nextLine().trim();
        String nameWithGroup = in.nextLine().trim();

        if (nameToMove.equalsIgnoreCase(nameWithGroup)) System.out.println(nameToMove + " " + NEEDS_OTHER);
        else if (gossipApp.isPeopleListEmpty() || !gossipApp.hasUser(nameToMove))
            System.out.println(nameToMove + " " + DOES_NOT_EXIST);
        else if (!gossipApp.hasUser(nameWithGroup)) System.out.println(nameWithGroup + " " + DOES_NOT_EXIST);
        else if (gossipApp.getUserLocation(nameToMove).getName().equals(HOME))
            System.out.printf("%s is %s!\n", nameToMove, AT_HOME);
        else if (!gossipApp.getUserLocation(nameToMove).getName().equalsIgnoreCase(gossipApp.getUserLocation(nameWithGroup).getName()))
            System.out.printf("%s is not in %s!\n", nameWithGroup, gossipApp.getUserLocation(nameToMove).getName());
        else if (gossipApp.alreadyGrouped(nameToMove, nameWithGroup))
            System.out.printf("%s and %s are already in the same group!\n", nameToMove, nameWithGroup);
        else {
            Iterator<Person> it = gossipApp.peopleIteratorGroup(nameWithGroup);
            String location = gossipApp.joinGroup(nameToMove, nameWithGroup).getName();

            System.out.print(nameToMove + " joined ");
            while (it.hasNext()) {
                System.out.print(it.next().getName());
                if (it.hasNext()) System.out.print(", ");
                else System.out.printf(", at the %s.\n", location);
            }
        }
    }

    private static void listGroups(Scanner in, App gossipApp) {
        String landmark = in.nextLine().trim();

        if (landmark.equals(HOME)) System.out.println(HOME_SURVEILLANCE);
        else if (gossipApp.isLandmarksEmpty() || !gossipApp.hasLandmark(landmark))
            System.out.printf("%s %s\n", landmark, DOES_NOT_EXIST);
        else if (gossipApp.groupsEmpty(landmark)) System.out.printf("Nobody is at %s!\n", landmark);
        else {
            Iterator<Group> itGroups = gossipApp.groupIterator(landmark);
            int size = gossipApp.getNumGroups(landmark);

            System.out.println(size + " groups at " + landmark + ":");
            while (itGroups.hasNext()) {
                Group group = itGroups.next();
                Iterator<Person> itPeople = group.peopleIterator();

                while (itPeople.hasNext()) {
                    Person next = itPeople.next();
                    if (itPeople.hasNext()) System.out.printf("%s, ", next.getName());
                    else System.out.printf("%s\n", next.getName());
                }
            }
        }
    }

    private static void isolate(Scanner in, App gossipApp) {
        String name = in.nextLine().trim();
        if (gossipApp.isPeopleListEmpty() || !gossipApp.hasUser(name))
            System.out.printf("%s %s\n", name, DOES_NOT_EXIST);
        else if (gossipApp.getUserLocation(name).getName().equals(HOME))
            System.out.printf("%s is %s!\n", name, AT_HOME);
        else if (gossipApp.groupSize(name) == 1) System.out.printf("%s is already alone!\n", name);
        else {
            gossipApp.isolate(name);
            System.out.printf("%s is now alone at %s.\n", name, gossipApp.getUserLocation(name).getName());
        }
    }

    private static void newGossip(Scanner in, App gossipApp) {
        String creator = in.nextLine().trim();
        int targetNum = in.nextInt();
        in.nextLine();

        if (gossipApp.isPeopleListEmpty() || !gossipApp.hasUser(creator)) {
            for (int i = 0; i < targetNum; i++)
                in.nextLine();
            in.nextLine();
            System.out.printf("%s %s\n", creator, DOES_NOT_EXIST);
        } else if (targetNum < 1) {
            in.nextLine();
            System.out.printf("Invalid number %d of gossip targets!\n", targetNum);
        } else {
            String names = "";
            String StringNameInvalid = "";
            boolean invalidName = false;
            Array<Person> targets = new ArrayClass<>();

            for (int i = 0; i < targetNum; i++) {
                String targetName = in.nextLine().trim();

                if (gossipApp.hasUser(targetName)) {
                    targets.insertLast(gossipApp.getUser(targetName));
                    names += targetName;
                    if (i + 1 == targetNum) names += "?";
                    else names += ", ";
                } else {
                    if (!invalidName) StringNameInvalid = targetName;
                    invalidName = true;
                }
            }

            String msg = in.nextLine().trim();

            if (invalidName) {
                System.out.printf("%s %s\n", StringNameInvalid, DOES_NOT_EXIST);
            } else if (gossipApp.hasGossip(creator, targetNum, targets, msg)) System.out.println(DUPLICATE);
            else {
                gossipApp.startGossip(creator, targetNum, targets, msg);
                System.out.printf("%s %s %s\n", GOSSIP_STRING, names, msg);
            }
        }
    }

    private static void shared(App gossipApp, String name) {
        Iterator<Gossip> it = gossipApp.shareGossip(name).iterator();
        Iterator<Person> peopleIt = gossipApp.getUser(name).getGroup().peopleIterator();
        System.out.printf("%s shared with ", name);
        while (peopleIt.hasNext()) {
            Person temp = peopleIt.next();
            if (!temp.getName().equals(name)) System.out.printf("%s, ", temp.getName());
        }
        System.out.printf("%s\n", SHARED_NEWS);
        while (it.hasNext()) {
            Gossip aux = it.next();

            System.out.printf("%s\n", aux.getGossip());
        }
    }

    private static void shareGossip(Scanner in, App gossipApp) {
        String name = in.nextLine().trim();
        if (gossipApp.isPeopleListEmpty() || !gossipApp.hasUser(name))
            System.out.printf("%s %s\n", name, DOES_NOT_EXIST);
        else if (gossipApp.groupSize(name) <= 1) System.out.printf("%s %s\n", name, ALONE_TO_GOSSIP);
        else if (gossipApp.getNumGossips(name) <= 0) System.out.printf("%s knows nothing!\n", name);
        else if (gossipApp.isSealed(name)) {
            if (!gossipApp.sealedHasSharable(name)) System.out.printf("%s %s\n", name, NO_SHARABLE_SEALED);
            else {
                shared(gossipApp, name);
            }
        } else {
            shared(gossipApp, name);
        }
    }

    private static void listGossipsTargeted(Scanner in, App gossipApp) {
        String name = in.nextLine().trim();

        if (gossipApp.isPeopleListEmpty() || !gossipApp.hasUser(name)) {
            System.out.printf("%s %s\n", name, DOES_NOT_EXIST);
            return;
        }

        Iterator<Gossip> gossipIterator = gossipApp.getGossipsAbout(name);

        if (!gossipIterator.hasNext()) System.out.printf("%s lives a very boring life!\n", name);
        else {
            System.out.printf("%s %s:\n", INFO_PERSON, name);
            while (gossipIterator.hasNext()) {
                Gossip gossip = gossipIterator.next();
                System.out.printf("%d %s\n", gossip.getKnownBySize(), gossip.getGossip());
            }
        }

    }

    private static void listKnownGossips(Scanner in, App gossipApp) {
        String name = in.nextLine().trim();

        if (gossipApp.isPeopleListEmpty() || !gossipApp.hasUser(name))
            System.out.printf("%s %s\n", name, DOES_NOT_EXIST);
        else if (gossipApp.getNumGossips(name) <= 0) System.out.printf("%s knows nothing!\n", name);
        else {
            System.out.printf("%s knows things:\n", name);
            Iterator<Gossip> it = gossipApp.gossipsKnowByIt(name);
            while (it.hasNext()) {
                Gossip gossip = it.next();
                //if (gossip != null)
                System.out.printf("%s\n", gossip.getGossip());
            }
        }
    }

    private static void hottest(App gossipApp) {
        if (gossipApp.isGossipListEmpty())
            System.out.println(GOSSIP_LIST_EMPTY);
        else if (gossipApp.getHottest() == null) {
            System.out.println(NO_HOTTEST);
        } else {
            Iterator <Gossip> it = gossipApp.getHottestArray();
            int times = gossipApp.getHottest().getShareNum();
            System.out.printf("%s %d times!\n", HOTTEST, times);
            while (it.hasNext()) {
                Gossip gossip = it.next();
                System.out.println(gossip.getGossip());
            }
        }
    }

}