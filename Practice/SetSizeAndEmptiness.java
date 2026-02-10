package Practice;

import java.util.HashSet;

    public class SetSizeAndEmptiness {
        static void main() {
            // Создаем HashSet для целых чисел
            HashSet<Integer> numbers = new HashSet<>();

            // Добавляем несколько чисел
            numbers.add(10);
            numbers.add(20);
            numbers.add(30);

            // Печатаем размер сета (количество элементов), метод size() возвращает число
            System.out.println("Size after adding: " + numbers.size()); // Выведет: 3

            // Очищаем сет (удаляем всё содержимое)
            numbers.clear();

            // Проверяем, пуст ли сет, метод isEmpty() возвращает true (если пусто) или false (если есть элементы)
            System.out.println("Is empty after clear(): " + numbers.isEmpty());
        }
    }

