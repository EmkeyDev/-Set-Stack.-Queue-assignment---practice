package Practice;

import java.util.ArrayDeque;

public class PeekVariants {
    public static void main(String[] args) {
        ArrayDeque<String> deque = new ArrayDeque<>();
        // Сначала проверяем на пустой очереди
        // Все эти методы вернут null, а не ошибку
        System.out.println("Empty peek(): " + deque.peek());
        System.out.println("Empty peekFirst(): " + deque.peekFirst());
        System.out.println("Empty peekLast(): " + deque.peekLast());

        // Добавляем элементы для проверки
        deque.add("First");
        deque.add("Middle");
        deque.add("Last");

        // Теперь смотрим на элементы в наполненной очереди
        // peek() и peekFirst() — это одно и то же
        System.out.println("Filled peek(): " + deque.peek());
        System.out.println("Filled peekFirst(): " + deque.peekFirst());

        // peekLast() смотрит на самый конец
        System.out.println("Filled peekLast(): " + deque.peekLast());

        // Проверяем, что элементы остались на месте
        System.out.println("Size after peeking: " + deque.size());
    }
}
