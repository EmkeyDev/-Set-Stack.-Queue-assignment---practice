package Practice;
import java.util.*;
public class Unique_Integers {
    static void main() {
        int[] numbers = {1, 2, 2, 3, 4, 4, 4, 5};
        HashSet<Integer> uniqueSet = new HashSet<>();
        for (int n : numbers) {
            uniqueSet.add(n);
        }
        System.out.println("Unique values: " + uniqueSet);

    }
}