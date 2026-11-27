package org.example;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        examples();
        menu();
    }

    private static void menu() {
        Scanner scanner = new Scanner(System.in);
        List<String> tasks = new ArrayList<>();

        while (true) {
            System.out.println("""
                    Меню:
                    1. Добавить задачу
                    2. Удалить первую задачу
                    3. Удалить задачу по номеру
                    4. Показать все задачи
                    5. Выход
                    """);
            System.out.print("Выберите команду: ");

            String input = scanner.nextLine();
            int command;

            try {
                command = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Неверная команда");
                continue;
            }

            switch (command) {
                case 1:
                    System.out.print("Введите текст задачи: ");
                    tasks.add(scanner.nextLine());
                    break;

                case 2:
                    if (tasks.isEmpty()) {
                        System.out.println("Список пуст");
                    } else {
                        tasks.remove(0);
                        System.out.println("Первая задача удалена");
                    }
                    break;

                case 3:
                    System.out.print("Введите номер задачи: ");
                    String inputnum = scanner.nextLine();

                    try {
                        int number = Integer.parseInt(inputnum);

                        if (number < 1 || number > tasks.size()) {
                            System.out.println("Неверный номер");
                        } else {
                            tasks.remove(number - 1);
                            System.out.println("Задача удалена");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Неверный номер");
                    }
                    break;

                case 4:
                    if (tasks.isEmpty()) {
                        System.out.println("Список пуст");
                    } else {
                        for (int i = 0; i < tasks.size(); i++) {
                            System.out.println((i + 1) + ". " + tasks.get(i));
                        }
                    }
                    break;

                case 5:
                    System.out.println("Программа завершена");
                    return;
            }
        }
    }

    public static List<List<String>> groupAnagrams(List<String> words) {
        Map<String, List<String>> groups = new LinkedHashMap<>();

        for (String word : words) {
            char[] letters = word.toCharArray();
            Arrays.sort(letters);
            String key = new String(letters);

            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
        }

        return new ArrayList<>(groups.values());
    }

    public static List<String> mostFrequentWords(String text, int n) {
        if (n <= 0) {
            return new ArrayList<>();
        }

        Map<String, Integer> frequencies = new LinkedHashMap<>();
        String[] words = text.toLowerCase(Locale.ROOT)
                .split("[^\\p{L}\\p{N}]+");

        for (String word : words) {
            if (!word.isEmpty()) {
                frequencies.put(word, frequencies.getOrDefault(word, 0) + 1);
            }
        }

        List<Map.Entry<String, Integer>> entries =
                new ArrayList<>(frequencies.entrySet());

        entries.sort((a, b) -> Integer.compare(b.getValue(), a.getValue()));

        List<String> result = new ArrayList<>();
        for (int i = 0; i < Math.min(n, entries.size()); i++) {
            result.add(entries.get(i).getKey());
        }

        return result;
    }

    public static void analyzeNumbers(List<Integer> numbers) {
        System.out.println("Исходный список: " + numbers);

        List<Integer> uniqueNumbers = new ArrayList<>();
        for (int number : numbers) {
            if (!uniqueNumbers.contains(number)) {
                uniqueNumbers.add(number);
            }
        }

        System.out.println("Уникальные элементы: " + uniqueNumbers);

        for (int number : uniqueNumbers) {
            int count = 0;
            for (int current : numbers) {
                if (current == number) {
                    count++;
                }
            }
            System.out.println(number + " - " + count + " " + "раза");
        }

        if (numbers.isEmpty()) {
            System.out.println("Список пуст");
            return;
        }

        int min = numbers.get(0);
        int max = numbers.get(0);
        int sum = 0;

        for (int number : numbers) {
            if (number < min) {
                min = number;
            }
            if (number > max) {
                max = number;
            }
            sum += number;
        }

        double average = (double) sum / numbers.size();

        System.out.println("Минимум: " + min);
        System.out.println("Максимум: " + max);
        System.out.println("Сумма: " + sum);
        System.out.println("Среднее арифметическое: " + average);
    }

    private static void examples() {

        List<String> words = List.of(
                "listen", "silent", "enlist",
                "hello", "world",
                "cat", "act", "tac"
        );

        System.out.println("Задание 2");
        System.out.println(groupAnagrams(words));

        String text = "java is great java is powerful "
                + "python is great too but java is java";

        System.out.println("\nЗадание 3");
        System.out.println(mostFrequentWords(text, 3));

        System.out.println("\nЗадание 4");
        List<Integer> numbers = new ArrayList<>(
                List.of(1, 2, 8, 1, 9, 8, 1, 7, 3, 9)
        );

        analyzeNumbers(numbers);
    }
}