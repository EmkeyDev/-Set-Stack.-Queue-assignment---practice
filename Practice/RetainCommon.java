package Practice;

import java.util.HashSet;
import java.util.Arrays;

public class RetainCommon {
   static void main() {
        HashSet<Integer> setX = new HashSet<>(Arrays.asList(1, 2, 3, 4));
        HashSet<Integer> setY = new HashSet<>(Arrays.asList(3, 4, 5, 6));
        //Оставляем в X только те элементы, которые одновременно есть и в X, и в Y.
        setX.retainAll(setY);
        // Печатаем результат
        System.out.println("All elements after retaintAll: " + setX);
    }
}
