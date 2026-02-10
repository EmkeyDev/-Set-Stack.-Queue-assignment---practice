package Practice;

import java.util.HashSet;
import java.util.Arrays;

public class BulkRemove {
   static void main() {
        // Создаем набор A
        HashSet<Integer> setA = new HashSet<>(Arrays.asList(1, 2, 3, 4));

        // Создаем набор B
        HashSet<Integer> setB = new HashSet<>(Arrays.asList(3, 4, 5, 6));

        // Удаляем из набора A все элементы, которые есть в наборе B
        setA.removeAll(setB);

        // Печатаем измененный набор A
        System.out.println("Set A after removeAll B: " + setA);
    }
}
