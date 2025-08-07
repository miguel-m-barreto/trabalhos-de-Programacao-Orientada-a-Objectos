package DataStructures;

public class QueueClassCircular<E> implements Queue<E> {//Circular queue with fixed size
    private final int SIZE;
    private final E[] elems;
    private int head, tail, numItems;

    /**
     * The queue is circular so no size is needed
     * to keep track of what object is next to leave the queue
     * we use 2 "pointers" head (beggining) and tail (end)
     *
     * @param size
     */
    @SuppressWarnings("unchecked")
    public QueueClassCircular(int size) {
        SIZE = size;
        elems = (E[]) new Object[SIZE];
        tail = -1; //tail is the last element added to the queue
        head = numItems = 0;
    }

    /**
     * check if queue is empty
     */
    public boolean isEmpty() {
        return numItems == 0;
    }

    public boolean isFull() {
        return numItems == getMaxSize();
    }

    /**
     * get the number of positions filled in the array
     *
     * @return numItems
     */
    public int getSize() {
        return numItems;
    }

    public void enqueue(E item) {
        if (numItems == getMaxSize()) {
            elems[head] = item;
            head = (head + 1) % elems.length;
            tail = (tail + 1) % elems.length;
        } else {
            tail = (tail + 1) % elems.length;
            elems[tail] = item;
            numItems++;
        }
    }

    public void incrementHead() {
        head = (head + 1) % elems.length;
    }

    public void decreaseHead() {
        if (numItems > 0) {
            head = (head - 1 + elems.length) % elems.length;
            tail = (tail - 1 + elems.length) % elems.length;
        }
    }

    public int getMaxSize() {
        return SIZE;
    }

    public E dequeue() {
        E item = elems[head];
        elems[head] = null;

        head = (head + 1) % elems.length;

        numItems--;

        return item;
    }

    public E dequeueAt(int index) {
        E item = get(index);

        if (index == 0) {
            dequeue();
        } else {
            for (int i = index; i < numItems - 1; i++) {
                elems[(head + i) % SIZE] = elems[(head + i + 1) % SIZE];
                elems[(head + i + 1) % SIZE] = null;
            }

            numItems--;
        }

        return item;
    }

    public E getFront() {
        return elems[head];
    }

    public E get(int index) {
        int aux = (head + index) % SIZE;
        return elems[aux];
    }

    public void setIndex(int newIndex) {
        head = newIndex;
    }

    public int searchIndexOf(E elem) {
        for (int i = 0; i < numItems; i++) {
            if (get(i) != null) {
                if (get(i).equals(elem)) {
                    return i;
                }
            }
        }
        return -1;
    }

    public Iterator<E> iterator() {
        return new QueueIteratorCircular<>(elems, numItems, head, tail);
    }
}
