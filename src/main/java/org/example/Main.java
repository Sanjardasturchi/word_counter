package org.example;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Я добавил цикл, чтобы было удобнее во время тестирования.
        while (true) {
            System.out.print("Введите строку: ");
            String input = scanner.nextLine();

            System.out.print("Введите количество совпадений (n): ");
            int n = scanner.nextInt();

            String[] words = input.split("\\s+");

            Map<String, Integer> wordCount = new HashMap<>();

            for (String word : words) {
                word = word.trim().toLowerCase(); // Kichik harflarga o'tkazish (ixtiyoriy)
                if (!word.isEmpty()) {
                    wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
                }
            }

            boolean found = false;
            for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
                if (entry.getValue() == n) {
                    System.out.println("Результат::  " + entry.getKey());
                    found = true;
                }
            }

            if (!found) {
                System.out.println("Нет слов, которые встречаются " + n + " раз(а).");
            }
            scanner.nextLine();
        }

        //canner.close();

    }
}