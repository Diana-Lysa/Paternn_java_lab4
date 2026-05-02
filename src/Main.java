import java.util.*;
import java.util.stream.*;

public class Main {

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Double> doubles = Arrays.asList(10.5, 20.0, 30.5);
        List<String> strings = Arrays.asList("Apple", "Banana", "kiwi", "Orange", "strawberry", "");

        // 1. Фільтрація непарних чисел
        System.out.println("1. Непарні числа: " + filterOdd(numbers));

        // 2. Середнє значення
        System.out.println("2. Середнє значення: " + findAverage(doubles));

        // 3. Сортування в алфавітному порядку
        System.out.println("3. Алфавітний порядок: " + sortAlphabetically(strings));

        // 4. Сума парних чисел
        System.out.println("4. Сума парних: " + sumOfEvens(numbers));

        // 5. Факторіал
        int n = 5;
        System.out.println("5. Факторіал " + n + ": " + calculateFactorial(n));

        // 6. Множення та підсумовування
        System.out.println("6. Сума: " + sumAll(numbers) + ", Добуток: " + multiplyAll(numbers));

        // 7. Квадрат кожного числа
        System.out.println("7. Квадрати чисел: " + squareNumbers(numbers));

        // 8. Сортування за довжиною
        System.out.println("8. Сортування за довжиною: " + sortByLength(strings));

        // 9. Кількість слів у реченні
        String sentence = "Java Stream API is powerful";
        System.out.println("9. Кількість слів: " + countWords(sentence));

        // 10. Перший непорожній рядок
        System.out.println("10. Перший непорожній: " + findFirstNonEmpty(strings));

        // 11. Чи всі починаються з великої літери
        System.out.println("11. Усі з великої: " + allStartWithUpper(strings));

        // 12. Друге за величиною число
        System.out.println("12. Друге за величиною: " + findSecondLargest(numbers));

        // 13. Найбільше парне число
        System.out.println("13. Найбільше парне: " + findMaxEven(numbers));
    }

    // Методи завдань

    // 1. Непарні числа
    public static List<Integer> filterOdd(List<Integer> list) {
        return list.stream().filter(n -> n % 2 != 0).collect(Collectors.toList());
    }

    // 2. Середнє значення
    public static double findAverage(List<Double> list) {
        return list.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
    }

    // 3. Сортування в алфавітному порядку
    public static List<String> sortAlphabetically(List<String> list) {
        return list.stream().sorted().collect(Collectors.toList());
    }

    // 4. Сума парних чисел
    public static int sumOfEvens(List<Integer> list) {
        return list.stream().filter(n -> n % 2 == 0).mapToInt(Integer::intValue).sum();
    }

    // 5. Факторіал
    public static long calculateFactorial(int n) {
        return LongStream.rangeClosed(1, n).reduce(1, (a, b) -> a * b);
    }

    // 6. Множення та підсумовування
    public static int sumAll(List<Integer> list) {
        return list.stream().reduce(0, Integer::sum);
    }

    public static int multiplyAll(List<Integer> list) {
        return list.stream().reduce(1, (a, b) -> a * b);
    }

    // 7. Квадрат кожного числа
    public static List<Integer> squareNumbers(List<Integer> list) {
        return list.stream().map(n -> n * n).collect(Collectors.toList());
    }

    // 8. Сортування за довжиною
    public static List<String> sortByLength(List<String> list) {
        return list.stream().sorted(Comparator.comparingInt(String::length)).collect(Collectors.toList());
    }

    // 9. Кількість слів у реченні
    public static long countWords(String sentence) {
        if (sentence == null || sentence.isEmpty()) return 0;
        return Arrays.stream(sentence.trim().split("\\s+")).count();
    }

    // 10. Перший непорожній рядок
    public static String findFirstNonEmpty(List<String> list) {
        return list.stream().filter(s -> !s.isEmpty()).findFirst().orElse("Не знайдено");
    }

    // 11. Перевірка на велику літеру
    public static boolean allStartWithUpper(List<String> list) {
        return list.stream()
                .filter(s -> !s.isEmpty())
                .allMatch(s -> Character.isUpperCase(s.charAt(0)));
    }

    // 12. Друге за величиною число
    public static Integer findSecondLargest(List<Integer> list) {
        return list.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(null);
    }

    // 13. Найбільше парне число
    public static Integer findMaxEven(List<Integer> list) {
        return list.stream().filter(n -> n % 2 == 0).max(Integer::compare).orElse(null);
    }
}