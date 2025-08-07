package DataStructures;

public class QueueIterator<E> implements Iterator<E> {
    private final int maxSIZE, start;
    private final E[] elems;
    private int size;
    private int current;

    public QueueIterator(E[] elems, int size, int current) {
        this.elems = elems;
        this.maxSIZE = size;
        this.start = current;
        init();
    }

    public void init() {
        this.current = start;
        this.size = maxSIZE;
    }

    public boolean hasNext() {
        return size > 0;
    }

    public E next() {
        E item = elems[current];

        current = (current + 1) % maxSIZE;

        size--;

        return item;
    }
}
