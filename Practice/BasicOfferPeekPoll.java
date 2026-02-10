package Practice;

import java.util.ArrayDeque;

public class BasicOfferPeekPoll {
    static void main() {
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        // Используем offer(), чтобы добавить числа в конец очереди
        // Это безопаснее, чем add(), так как не выкинет ошибку при переполнении
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        // Смотрим на первый элемент, не удаляя его
        System.out.println("First queue: " + queue.peek());

        // Извлекаем и печатаем элементы, пока очередь не опустеет
        while (!queue.isEmpty()) {
            // poll() берет первый элемент и удаляет его из очереди до тех пор пока не опустеет
            System.out.println("Delete: " + queue.poll());
        }
    }
}

