package Practice;

import java.util.HashSet;
import java.util.Arrays;

public class BulkAdd {

   static void main() {
        // Создаем первый набо чисел (set1)
        HashSet<Integer> set1 = new HashSet<>(Arrays.asList(1, 2, 3));

        // Создаем второй набор чисел (set2)
        HashSet<Integer> set2 = new HashSet<>(Arrays.asList(3, 4, 5));

        // Используем addAll(), чтобы добавить все элементы из set2 в set1
        set1.addAll(set2);

        // Печатаем результат
        System.out.println("Result after addAll: " + set1);
    }
}

