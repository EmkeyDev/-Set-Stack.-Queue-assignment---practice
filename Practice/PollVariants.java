package Practice;

import java.util.ArrayDeque;

public class PollVariants {
    static void main() {
        // Создаем двустороннюю очередь и наполняем её
        ArrayDeque<String> deque = new ArrayDeque<>();
        deque.add("A");
        deque.add("B");
        deque.add("C");
        deque.add("D");
        deque.add("E");

        System.out.println("Polled via poll(): " + deque.poll()); // Извлечет "A"

        System.out.println("Polled via pollFirst(): " + deque.pollFirst()); // Извлечет "B"

        System.out.println("Polled via pollLast(): " + deque.pollLast()); // Извлечет "E"

        // Извлекаем оставшееся, пока не станет пусто
        System.out.println("Remaining elements:");
        while (!deque.isEmpty()) {
            // Чередуем извлечение для демонстрации
            System.out.println("Polled: " + deque.poll());
        }

        // Проверка на пустой очереди (вернет null)
        System.out.println("Poll on empty: " + deque.poll());
    }
}
