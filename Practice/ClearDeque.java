package Practice;

import java.util.ArrayDeque;

public class ClearDeque {
    static void main() {
        ArrayDeque<String> deque = new ArrayDeque<>();
        deque.add("A");
        deque.add("B");
        deque.add("C");
        // Вызываем clear(), чтобы мгновенно удалить все элементы
        deque.clear();

        // Проверяем, что метод peek() возвращает null (так как данных нет)
        System.out.println("Result peek() after clear: " + deque.peek());

        // Проверяем, что метод isEmpty() возвращает true
        System.out.println("Queue (isEmpty): " + deque.isEmpty());

        // Проверяем размер (должен быть 0)
        System.out.println("Size after clear: " + deque.size());
    }
}
