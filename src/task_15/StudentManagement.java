package task_15;
import java.util.Arrays;
import java.util.Comparator;

class Student {
    private final String name;
    private final int age;
    private final double averageScore;

    // Конструктор
    public Student(String name, int age, double averageScore) {
        this.name = name;
        this.age = age;
        this.averageScore = averageScore;
    }

    // Геттеры
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getAverageScore() {
        return averageScore;
    }

    @Override
    public String toString() {
        return "Студент{" +
                "имя='" + name + '\'' +
                ", возраст=" + age +
                ", средний балл=" + averageScore +
                '}';
    }
}

public class StudentManagement {
    public static void main(String[] args) {
        // Создание массива студентов
        Student[] students = {
                new Student("Алексей", 20, 8.5),
                new Student("Мария", 22, 9.2),
                new Student("Петр", 19, 7.5),
                new Student("Ирина", 21, 8.0),
                new Student("Сергей", 23, 8.8)
        };

        // Сортировка по среднему баллу
        Arrays.sort(students, Comparator.comparingDouble(Student::getAverageScore).reversed());
        System.out.println("Сортировка студентов по среднему баллу:");
        for (Student student : students) {
            System.out.println(student);
        }

        // Сортировка по имени
        Arrays.sort(students, Comparator.comparing(Student::getName));
        System.out.println("\nСортировка студентов по имени:");
        for (Student student : students) {
            System.out.println(student);
        }

        // Вывод студентов с AVG баллом выше 8
        System.out.println("\nСтуденты с средним баллом выше 8:");
        for (Student student : students) {
            if (student.getAverageScore() > 8) {
                System.out.println(student);
            }
        }
    }
}
