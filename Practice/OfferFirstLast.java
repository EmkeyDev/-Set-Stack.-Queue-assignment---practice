package Practice;
import java.util.ArrayDeque;

public class OfferFirstLast {
    public static void main(String[] args) {
        ArrayDeque<String> deque = new ArrayDeque<>();

        // Добавляем в начало и печатаем результат (true/false)
        boolean firstResult = deque.offerFirst("First");
        System.out.println("Результат offerFirst: " + firstResult);

        // Добавляем в конец и печатаем результат (true/false)
        boolean lastResult = deque.offerLast("Last");
        System.out.println("Результат offerLast: " + lastResult);

        // Печатаем всё содержимое очереди
        System.out.println("Содержимое Deque: " + deque);
    }}