package Practice;

import java.util.ArrayDeque;

public class StackBehavior {
   static void main() {
        // Создаем ArrayDeque для работы в режиме стека
        ArrayDeque<String> stack = new ArrayDeque<>();

        // Добавляем (push) 3 элемента в стек
        // Каждый новый элемент ложится сверху предыдущего
        stack.push("Book 1");
        stack.push("Book 2");
        stack.push("Book 3");

        // Смотрим на верхний элемент, не удаляя его
        System.out.println("Top of stack (peek): " + stack.peek());

        // Извлекаем (pop) все элементы, пока стек не опустеет
        while (!stack.isEmpty()) {
            // pop() забирает самый ВЕРХНИЙ элемент и удаляет его
            System.out.println("Popped: " + stack.pop());
        }
    }
}
