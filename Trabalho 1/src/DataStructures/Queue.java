package DataStructures;

public interface Queue<E> {
    boolean isEmpty();

    int getSize();

    void enqueue(E item);

    void setIndex(int newIndex);

    void incrementHead();

    boolean isFull();

    E dequeue();

    E getFront();

    E dequeueAt(int index);

    int searchIndexOf(E elem);

    Iterator<E> iterator();

    E get(int index);

    void decreaseHead();
}
