package DataStructures;

public class QueueClass<E> implements Queue<E> {
    public E[] elems;
    protected int head, tail, numItems;
    private int size = 50;

    @SuppressWarnings("unchecked")
    public QueueClass() {
        elems = (E[]) new Object[size];
        head = 0;
        tail = -1;
        numItems = 0;
    }

    public boolean isEmpty() {
        return numItems == 0;
    }

    public boolean isFull() {
        return numItems == size;
    }

    public int getSize() {
        return numItems;
    }

    public void enqueue(E item) {
        if (isFull()) resize();

        tail++;
        elems[tail] = item;

        numItems++;
    }

    @SuppressWarnings("unchecked")
    public E dequeue() {
        E item = elems[head];

        E[] tmp = (E[]) new Object[size];
        for (int i = 1; i < numItems; i++)
            tmp[i - 1] = get(i);
        elems = tmp;

        if (numItems > 0) {
            numItems--;
        }

        return item;
    }

    public E getFront() {
        return elems[head];
    }

    public E get(int index) {
        int aux = (head + index) % numItems;
        return elems[aux];
    }

    public E dequeueAt(int index) {
        return null;
    }

    public int searchIndexOf(E elem) {
        for (int i = 0; i < numItems; i++) {
            if (get(i).equals(elem)) {
                return i;
            }
        }
        return -1;
    }

    public void decreaseHead() {
        if (head == 0) head = numItems - 1;
        else head = (head - 1) % numItems;
    }
    public void incrementHead() {
        head = (head + 1) % numItems;
        //numItems--;
    }

    public int getMaxSize() {
        return size;
    }

    public void setIndex(int newIndex) {
        head = head + newIndex;
    }

    public Iterator<E> iterator() {
        return new QueueIterator<E>(elems, numItems, head);
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        size = size * 2;
        E[] tmp = (E[]) new Object[size];
        for (int i = 0; i < numItems; i++)
            tmp[i] = get(i);
        elems = tmp;
    }
}
