package Practice;

import java.util.HashSet;
import java.util.Arrays;

public class RemoveElements {
    static void main() {
        // Создаем HashSet и сразу добавляем в него 5 имен
        HashSet<String> names = new HashSet<>(Arrays.asList("Alice", "Bob", "Charlie", "David", "Eve"));

        // Выводим список до изменения
        System.out.println("Beginning set: " + names);

        // Пытаемся удалить одно имя ("Charlie")
        boolean succeeded = names.remove("Charlie");

        // Выводим результат операции (удалось или нет)
        System.out.println("Removal succeeded: " + succeeded);

        // Печатаем список имен, которые остались в наборе
        System.out.println("Resulting set: " + names);
    }
}

