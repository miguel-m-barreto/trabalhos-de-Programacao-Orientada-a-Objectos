package app.comparators;

import java.util.Comparator;

public class IgnoreCaseComparator<E> implements Comparator<E> {
    @Override
    public int compare(E o1, E o2) {

        if (o1 instanceof String && o2 instanceof String) {
            String str1 = (String) o1;
            String str2 = (String) o2;
            return str1.compareToIgnoreCase(str2);
        }

        return 0; // Default comparison (no case-insensitive comparison applied)
    }
}