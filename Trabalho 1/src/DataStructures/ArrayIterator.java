package DataStructures;

public class ArrayIterator<E> implements Iterator<E> {
    private final E[] elems;
    private final int counter;
    private int current;

    public ArrayIterator(E[] elems, int counter) {
        this.elems = elems;
        this.counter = counter;
        init();
    }

    public void init() {
        current = 0;
    }

    public boolean hasNext() {
        return current < counter;
    }

    public E next() {
        return elems[current++];
    }
}
