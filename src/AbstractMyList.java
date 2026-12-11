import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Базовый класс с общей логикой для всех реализаций {@link MyList}.
 */
public abstract class AbstractMyList<T> implements MyList<T> {

    protected int size = 0;

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean contains(T element) {
        return indexOf(element) != -1;
    }

    /**
     * Проверка индекса при чтении или удалении существующего элемента: [0, size - 1].
     */
    protected void checkElementIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Индекс: " + index + ", Размер: " + size);
        }
    }

    /**
     * Проверка индекса при вставке нового элемента: [0, size].
     */
    protected void checkPositionIndex(int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Индекс для вставки: " + index + ", Размер: " + size);
        }
    }

    /**
     * Проверка, что список не пуст перед извлечением/удалением элементов.
     */
    protected void checkNotEmpty() {
        if (isEmpty()) {
            throw new NoSuchElementException("Невозможно выполнить операцию: список пуст");
        }
    }

    @Override
    public String toString() {
        if (isEmpty()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder("[");
        Iterator<T> iterator = iterator();
        while (iterator.hasNext()) {
            sb.append(iterator.next());
            if (iterator.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}