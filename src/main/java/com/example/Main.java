package com.example;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static final Translator translator = new Translator();
    private static Scanner scanner;

    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        scanner = new Scanner(System.in, StandardCharsets.UTF_8);

        fillInitialDictionary();
        boolean running = true;

        while (running) {
            printMenu();
            String choice = readLine("Ваш вибір: ");

            switch (choice) {
                case "1" -> addWord();
                case "2" -> showDictionary();
                case "3" -> translatePhrase();
                case "0" -> running = false;
                default -> System.out.println("Невідома команда: " + choice);
            }
        }

        System.out.println("Роботу завершено");
    }

    private static void fillInitialDictionary() {
        translator.addWord("hello", "привіт");
        translator.addWord("world", "світ");
        translator.addWord("I", "я");
        translator.addWord("love", "люблю");
        translator.addWord("programming", "програмування");
        translator.addWord("good", "добрий");
        translator.addWord("morning", "ранок");
        translator.addWord("how", "як");
        translator.addWord("are", "є");
        translator.addWord("you", "ти");
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("1 - додати пару слів до словника");
        System.out.println("2 - показати словник");
        System.out.println("3 - перекласти фразу");
        System.out.println("0 - вихід");
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.hasNextLine() ? scanner.nextLine().trim() : "0";
    }

    private static void addWord() {
        String english = readLine("Англійське слово: ");
        String ukrainian = readLine("Український переклад: ");

        try {
            translator.addWord(english, ukrainian);
            System.out.println("Пару слів додано до словника");
        } catch (IllegalArgumentException e) {
            System.out.println("Некоректні дані: " + e.getMessage());
        }
    }

    private static void showDictionary() {
        Map<String, String> words = translator.getDictionary();

        if (words.isEmpty()) {
            System.out.println("Словник порожній");
            return;
        }

        System.out.println("Словник:");
        words.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry -> System.out.println(
                        entry.getKey() + " - " + entry.getValue()));
    }

    private static void translatePhrase() {
        String phrase = readLine("Введіть фразу англійською: ");

        if (phrase.isBlank()) {
            System.out.println("Фраза не може бути порожньою");
            return;
        }

        System.out.println("Переклад: " + translator.translate(phrase));
    }
}
