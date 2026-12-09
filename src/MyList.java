public interface MyList<T> extends Iterable<T> {

    // Добавление элементов
    void addFirst(T element);
    void addLast(T element);
    void add(int index, T element);

    // Удаление элементов
    T removeFirst();
    T removeLast();
    T remove(int index);
    boolean remove(T element);

    // Доступ и поиск
    T get(int index);
    int indexOf(T element);
    boolean contains(T element);

    // Служебные операции
    int size();
    boolean isEmpty();
    void clear();
}
