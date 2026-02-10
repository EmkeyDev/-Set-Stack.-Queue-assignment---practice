package Practice;
import java.util.ArrayDeque;

public class AddFirstLast {
    public static void main(String[] args) {
        ArrayDeque<Integer> deque = new ArrayDeque<>();

        // Добавляем число 20 в обычный конец списка
        deque.addLast(20);

        // Добавляем число 10 в самое НАЧАЛО (перед 20)
        deque.addFirst(10);

        // Добавляем число 30 снова в КОНЕЦ (после 20)
        deque.addLast(30);
        //[10, 20, 30]

        // Проходим циклом (итерируемся) и печатаем элементы в порядке их расположения
        for (Integer num : deque) {
            System.out.println(num);
        }
    }
}

