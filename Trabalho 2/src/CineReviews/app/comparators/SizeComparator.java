package app.comparators;

import app.people.artists.Artist;

import java.util.Comparator;
import java.util.Iterator;
import java.util.SortedSet;

public class SizeComparator implements Comparator<SortedSet<Artist>> {
    @Override
    public int compare(SortedSet<Artist> o1, SortedSet<Artist> o2) {
        Iterator<Artist> it1 = o1.iterator();
        Iterator<Artist> it2 = o2.iterator();
        int comp = 0;

        if (o1.size() > o2.size()) {
            return -1;
        } else if (o1.size() < o2.size()) {
            return 1;
        }

        while (it1.hasNext() && it2.hasNext() && comp == 0) {
            comp = it1.next().getName().compareTo(it2.next().getName());
        }
        return comp;
    }
}
