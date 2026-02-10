package Practice;

import java.util.ArrayDeque;
import java.util.Arrays;

public class RemoveOccurrence {
   static void main() {
        ArrayDeque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b", "c", "b", "a"));
        System.out.println(deque);

        // Удаляем первое вхождение буквы "b"
        // Программа идет от начала к концу и удаляет первую встреченную "b"
        deque.removeFirstOccurrence("b");
        System.out.println("After removeFirstOccurrence('b'): " + deque);

        // Удаляем последнее вхождение буквы "a"
        // Программа идет от конца к началу и удаляет первую встреченную "a"
        deque.removeLastOccurrence("a");
        System.out.println("After removeLastOccurrence('a'): " + deque);
    }
}