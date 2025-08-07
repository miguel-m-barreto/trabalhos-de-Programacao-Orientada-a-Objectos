package DataStructures;

public class QueueIteratorCircular<E> implements Iterator<E> {
    private final int maxSIZE, start;
    private final E[] elems;
    private int size;
    private int current;
    private int tail;

    public QueueIteratorCircular(E[] elems, int size, int head, int tail) {
        this.elems = elems;
        this.maxSIZE = size;
        this.start = head;
        this.tail = tail;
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

        current = (current + 1) % elems.length;

        size--;


        return item;
    }

}
