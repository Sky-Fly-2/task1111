import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * Реализация односвязного циклического списка с указателем на хвост (tail).
 * В непустом списке tail.next всегда указывает на первый элемент (head).
 */
public class CircularLinkedList<T> extends AbstractMyList<T> {

    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
        }
    }

    private Node<T> tail;

    @Override
    public void addFirst(T element) {
        Node<T> newNode = new Node<>(element);
        if (isEmpty()) {
            newNode.next = newNode; // замыкаем единственный узел сам на себя
            tail = newNode;
        } else {
            newNode.next = tail.next;
            tail.next = newNode;
        }
        size++;
    }

    @Override
    public void addLast(T element) {
        addFirst(element);
        tail = tail.next; // новый элемент, вставленный перед старой головой, становится новым хвостом
    }

    @Override
    public void add(int index, T element) {
        checkPositionIndex(index);
        if (index == 0) {
            addFirst(element);
            return;
        }
        if (index == size) {
            addLast(element);
            return;
        }

        Node<T> prevNode = getNode(index - 1);
        Node<T> newNode = new Node<>(element);
        newNode.next = prevNode.next;
        prevNode.next = newNode;
        size++;
    }

    @Override
    public T removeFirst() {
        checkNotEmpty();
        Node<T> head = tail.next;
        T removedData = head.data;

        if (size == 1) {
            tail = null;
        } else {
            tail.next = head.next;
        }

        head.data = null;
        head.next = null;
        size--;
        return removedData;
    }

    @Override
    public T removeLast() {
        checkNotEmpty();
        if (size == 1) {
            return removeFirst();
        }

        Node<T> prevNode = getNode(size - 2);
        Node<T> removedNode = tail;
        T removedData = removedNode.data;

        prevNode.next = tail.next; // замыкаем новый хвост на голову
        tail = prevNode;

        removedNode.data = null;
        removedNode.next = null;
        size--;
        return removedData;
    }

    @Override
    public T remove(int index) {
        checkElementIndex(index);
        if (index == 0) {
            return removeFirst();
        }
        if (index == size - 1) {
            return removeLast();
        }

        Node<T> prevNode = getNode(index - 1);
        Node<T> target = prevNode.next;
        T removedData = target.data;

        prevNode.next = target.next;
        target.data = null;
        target.next = null;
        size--;
        return removedData;
    }

    @Override
    public boolean remove(T element) {
        if (isEmpty()) {
            return false;
        }

        Node<T> prev = tail;
        Node<T> current = tail.next; // начинаем с головы

        for (int i = 0; i < size; i++) {
            if (Objects.equals(current.data, element)) {
                if (size == 1) {
                    tail = null;
                } else {
                    prev.next = current.next;
                    if (current == tail) {
                        tail = prev;
                    }
                }
                current.data = null;
                current.next = null;
                size--;
                return true;
            }
            prev = current;
            current = current.next;
        }
        return false;
    }

    @Override
    public T get(int index) {
        checkElementIndex(index);
        return getNode(index).data;
    }

    @Override
    public int indexOf(T element) {
        if (isEmpty()) {
            return -1;
        }
        Node<T> current = tail.next;
        for (int i = 0; i < size; i++) {
            if (Objects.equals(current.data, element)) {
                return i;
            }
            current = current.next;
        }
        return -1;
    }

    @Override
    public void clear() {
        if (isEmpty()) {
            return;
        }
        Node<T> current = tail.next;
        for (int i = 0; i < size; i++) {
            Node<T> next = current.next;
            current.data = null;
            current.next = null;
            current = next;
        }
        tail = null;
        size = 0;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Node<T> current = isEmpty() ? null : tail.next;
            private int visitedCount = 0;

            @Override
            public boolean hasNext() {
                return visitedCount < size;
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                T data = current.data;
                current = current.next;
                visitedCount++;
                return data;
            }
        };
    }

    private Node<T> getNode(int index) {
        if (index == size - 1) {
            return tail;
        }
        Node<T> current = tail.next;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current;
    }
}