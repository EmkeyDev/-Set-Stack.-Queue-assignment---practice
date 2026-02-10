package Practice;

import java.util.*;

public class Check_Membership {
    static HashSet<String> allowedUsers = new HashSet<>();
    static void main() {

        allowedUsers.add("Alice");
        allowedUsers.add("Bob");
        // Проверка для теста
        System.out.println(isAllowed("Alice")); // Напечатает true
        System.out.println(isAllowed("Ivan"));  // Напечатает false
    }
    public static boolean isAllowed(String name) {
        // Используем условие if
        if (allowedUsers.contains(name)) {
            return true;  // Если имя есть в списке — разрешаем
        } else {
            return false; // Если имени нет — запрещаем
        }
    }
}
