package Practice;

import java.util.Arrays;
import java.util.HashSet;

public class DeduplicateWords {
    static void main() {
        // Исходное предложение с повторяющимися словами
        String sentence = "programming is interesting and programming is cool.";

        // Разрезаем строку на части (слова) по пробелу
        String[] words = sentence.split(" ");

        // Создаем HashSet и добавляем в него все слова из массива
        // Сет автоматически "выкинет" дубликаты (слова "программирование" и "это" останутся в одном экземпляре)
        HashSet<String> uniqueWords = new HashSet<>(Arrays.asList(words));

        // Печатаем результат
        System.out.println("unique words: " + uniqueWords);
    }
}

