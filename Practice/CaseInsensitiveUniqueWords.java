package Practice;

import java.util.HashSet;

public class CaseInsensitiveUniqueWords {
        static void main() {
            // Массив слов с разным регистром
            String[] words = {"Apple", "apple", "APPLE", "Banana", "banana"};

            // Создаем HashSet для хранения
            HashSet<String> uniqueTerms = new HashSet<>();

            // Проходим циклом по каждому слову
            for (String word : words) {
                // Приводим слово к нижнему регистру перед добавлением
                // "Apple", "apple" и "APPLE" превратятся в одно и то же слово: "apple"
                String normalizedWord = word.toLowerCase();

                // HashSet увидит, что "apple" уже есть, и не будет добавлять дубликаты
                uniqueTerms.add(normalizedWord);
            }

            // Печатаем результат (в сете останется только 2 слова)
            System.out.println("Уникальные термины: " + uniqueTerms);
        }
    }


