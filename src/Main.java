import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.function.Supplier;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Демонстрация подмены реализаций (Полиморфизм) ===\n");

        // Один и тот же метод работает с разными реализациями через общий интерфейс MyList
        MyList<String> doublyList = new DoublyLinkedList<>();
        processList("Двусвязный список (DoublyLinkedList)", doublyList);

        MyList<String> circularList = new CircularLinkedList<>();
        processList("Циклический список (CircularLinkedList)", circularList);

        System.out.println("=== Запуск автоматических проверок граничных случаев ===\n");
        runTestSuite("DoublyLinkedList", DoublyLinkedList::new);
        runTestSuite("CircularLinkedList", CircularLinkedList::new);
        System.out.println("\nВсе тесты для обеих реализаций успешно пройдены!");
    }

    /**
     * Клиентский код зависит только от абстракции MyList, а не от конкретных классов.
     */
    private static void processList(String title, MyList<String> list) {
        System.out.println("--- " + title + " ---");
        list.addLast("Java");
        list.addLast("Python");
        list.addFirst("C++");
        list.add(2, "Go");
        System.out.println("После добавлений: " + list + " (размер: " + list.size() + ")");

        System.out.print("Обход через for-each: ");
        for (String lang : list) {
            System.out.print(lang + " -> ");
        }
        System.out.println("КОНЕЦ");

        list.removeFirst();
        list.removeLast();
        list.remove("Go");
        System.out.println("После удалений: " + list + "\n");
    }

    /**
     * Единый набор тестов для проверки корректности любой реализации MyList.
     */
    private static void runTestSuite(String name, Supplier<MyList<String>> factory) {
        // 1. Проверка пустого списка
        MyList<String> list = factory.get();
        assertTrue(list.isEmpty(), name + ": новый список должен быть пустым");
        assertEquals(0, list.size(), name + ": размер пустого списка должен быть 0");
        assertEquals("[]", list.toString(), name + ": строковое представление пустого списка");
        assertThrows(NoSuchElementException.class, list::removeFirst, name + ": removeFirst на пустом");
        assertThrows(NoSuchElementException.class, list::removeLast, name + ": removeLast на пустом");
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(0), name + ": get(0) на пустом");

        // 2. Проверка одного элемента
        list.addFirst("One");
        assertEquals(1, list.size(), name + ": размер после добавления 1 элемента");
        assertEquals("One", list.get(0), name + ": получение единственного элемента");
        assertEquals("One", list.removeLast(), name + ": удаление единственного элемента через removeLast");
        assertTrue(list.isEmpty(), name + ": список должен стать пустым");

        // 3. Проверка вставки по индексам и граничных исключений
        list.add(0, "B");
        list.add(0, "A");
        list.add(2, "D");
        list.add(2, "C");
        assertEquals("[A, B, C, D]", list.toString(), name + ": порядок элементов после вставок");
        assertThrows(IndexOutOfBoundsException.class, () -> list.add(-1, "X"), name + ": отрицательный индекс");
        assertThrows(IndexOutOfBoundsException.class, () -> list.add(5, "X"), name + ": индекс больше size");

        // 4. Поиск и удаление по значению (включая дубликаты и отсутствующие)
        list.addLast("B"); // [A, B, C, D, B]
        assertEquals(1, list.indexOf("B"), name + ": indexOf должен вернуть первое вхождение");
        assertTrue(list.contains("C"), name + ": contains для существующего элемента");
        assertTrue(list.remove("B"), name + ": удаление первого вхождения B");
        assertEquals("[A, C, D, B]", list.toString(), name + ": список после удаления первого B");
        assertTrue(list.remove("B"), name + ": удаление хвоста по значению");
        assertEquals("[A, C, D]", list.toString(), name + ": список после удаления хвоста");
        assertTrue(!list.remove("NotExists"), name + ": удаление несуществующего элемента");

        // 5. Очистка и повторное использование
        list.clear();
        assertTrue(list.isEmpty(), name + ": список пуст после clear()");
        list.addLast("New");
        assertEquals("[New]", list.toString(), name + ": повторное добавление после clear()");

        System.out.println("[OK] " + name + " прошёл все проверки.");
    }

    private static void assertEquals(Object expected, Object actual, String message) {
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError(message + " | Ожидалось: " + expected + ", получено: " + actual);
        }
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static void assertThrows(Class<? extends Throwable> expectedType, Runnable action, String message) {
        try {
            action.run();
        } catch (Throwable ex) {
            if (expectedType.isInstance(ex)) {
                return;
            }
            throw new AssertionError(message + " | Неверный тип исключения: " + ex.getClass().getName());
        }
        throw new AssertionError(message + " | Ожидалось исключение " + expectedType.getSimpleName());
    }
}