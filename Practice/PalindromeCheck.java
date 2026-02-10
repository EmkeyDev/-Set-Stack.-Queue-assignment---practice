package Practice;

import java.util.ArrayDeque;

public class PalindromeCheck {
    static void main() {
        String word = "radar";
        boolean isPalindrome = checkPalindrome(word);

        if (isPalindrome) {
            System.out.println("The word '" + word + "' is a palindrome!");
        } else {
            System.out.println("The word '" + word + "' is NOT a palindrome.");
        }
    }

    public static boolean checkPalindrome(String text) {
        ArrayDeque<Character> deque = new ArrayDeque<>();

        // Добавляем каждый символ строки в очередь
        for (char c : text.toLowerCase().toCharArray()) {
            deque.addLast(c);
        }

        // Сравниваем символы с начала и с конца, пока в очереди больше 1 символа
        while (deque.size() > 1) {
            // pollFirst() берет первый символ, pollLast() — последний
            Character first = deque.pollFirst();
            Character last = deque.pollLast();

            // Если они не совпадают — это не палиндром
            if (!first.equals(last)) {
                return false;
            }
        }

        // Если мы дошли до конца и не нашли несовпадений — это палиндром
        return true;
    }
}
