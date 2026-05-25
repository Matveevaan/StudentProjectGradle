package org.example;


import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // ЗАДАЧА 1
        System.out.println("=== ЗАДАЧА 1: Stream API ===\n");
        task1();

        // ЗАДАЧА 2
        System.out.println("\n=== ЗАДАЧА 2: Работа с файлами ===\n");
        task2();

        // ЗАДАЧА 3
        System.out.println("\n=== ЗАДАЧА 3: JSON с Gson ===\n");
        task3();
    }

    // Задача 1: Поиск студентов с оценкой выше 80
    public static void task1() {
        List<Student> students = List.of(
                new Student("Ivan", "A", 85),
                new Student("Anna", "B", 92),
                new Student("Petr", "A", 60),
                new Student("Maria", "B", 74),
                new Student("Oleg", "A", 95),
                new Student("Elena", "C", 88)
        );

        List<String> topStudents = students.stream()
                .filter(s -> s.getGrade() > 80)
                .sorted((s1, s2) -> s2.getGrade() - s1.getGrade())
                .map(Student::getName)
                .toList();

        System.out.println("Студенты с оценкой выше 80 (по убыванию):");
        topStudents.forEach(name -> System.out.println("  • " + name));
    }

    // Задача 2: Чтение из файла и запись плохих студентов
    public static void task2() {
        try {
            // Читаем файл
            List<String> lines = Files.readAllLines(Paths.get("students.txt"));
            List<String> badStudents = new ArrayList<>();

            for (String line : lines) {
                if (line.trim().isEmpty()) continue;

                String[] parts = line.split(";");
                String name = parts[0];
                String group = parts[1];
                int grade = Integer.parseInt(parts[2]);

                if (grade < 70) {
                    badStudents.add(line);
                    System.out.println("Найден плохой студент: " + name + " (оценка " + grade + ")");
                }
            }

            // Записываем в файл
            Files.write(Paths.get("bad_students.txt"), badStudents);
            System.out.println("\nРезультат сохранён в файл: bad_students.txt");

        } catch (IOException e) {
            System.out.println("ОШИБКА: Файл students.txt не найден!");
            System.out.println("Создайте файл students.txt в корне проекта.");
        }
    }

    // Задача 3: Работа с JSON
    public static void task3() {
        try {
            // Создаём объекты
            User user = new User("Frank", 27, true);
            Profile profile = new Profile(
                    user,
                    "Java developer",
                    List.of("Java", "SQL", "Git")
            );

            // Создаём Gson с красивым форматированием
            Gson gson = new GsonBuilder()
                    .setPrettyPrinting()
                    .create();

            // Преобразуем в JSON
            String json = gson.toJson(profile);
            System.out.println("Созданный JSON:");
            System.out.println(json);

            // Записываем в файл
            Files.writeString(Paths.get("profile.json"), json);
            System.out.println("\nJSON записан в файл: profile.json");

            // Читаем обратно
            String readJson = Files.readString(Paths.get("profile.json"));
            Profile restoredProfile = gson.fromJson(readJson, Profile.class);

            System.out.println("\n=== Прочитанный профиль ===");
            System.out.println(restoredProfile);

        } catch (Exception e) {
            System.out.println("Ошибка в задаче 3: " + e.getMessage());
            e.printStackTrace();
        }
    }
}