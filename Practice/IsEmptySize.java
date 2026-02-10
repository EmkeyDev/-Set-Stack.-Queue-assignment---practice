package Practice;

import java.util.ArrayDeque;

public class IsEmptySize {
   static void main() {
        ArrayDeque<String> deque = new ArrayDeque<>();
        System.out.println("Start:\nSize: " + deque.size() + ", Is Empty: " + deque.isEmpty());
        deque.add("First");
        deque.add("Second");
        // Состояние после добавления
        System.out.println("After Add:\nSize: " + deque.size() + ", Is Empty: " + deque.isEmpty());

        // Удаляем один элемент
        deque.removeFirst();
        // Состояние после удаления одного
        System.out.println("After Remove One:\nSize: " + deque.size() + ", Is Empty: " + deque.isEmpty());

        // Очищаем всё
        deque.clear();
        // Финальное состояние
        System.out.println("After Clear:\nSize: " + deque.size() + ", Is Empty: " + deque.isEmpty());
    }
}
