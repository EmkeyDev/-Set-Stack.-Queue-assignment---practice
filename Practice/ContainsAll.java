package Practice;
import java.util.Arrays;
import java.util.HashSet;

public class ContainsAll{

   static void main() {
        HashSet<String> setA = new HashSet<>(Arrays.asList("A", "B", "C"));
        HashSet<String> setB = new HashSet<>(Arrays.asList("A", "C"));

        // Проверяем, содержит ли набор A ВСЕ элементы из набора B. Метод возвращает true, если каждое слово из B есть в списке A.
        if (setA.containsAll(setB)) {
            // Дружелюбное сообщение, если всё на месте
            System.out.println("Good!");
        } else {
            // Сообщение, если чего-то не хватает
            System.out.println("Bad!");
        }
    }
}
