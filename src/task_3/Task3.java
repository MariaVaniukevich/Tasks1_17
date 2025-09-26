package task_3;

import java.util.Scanner;
// Написать программу, вычисляющую площадь треугольника по трем сторонам (формулу Герона)

public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите длину первой стороны ");
        double a = scanner.nextDouble();

        System.out.print("Введите длину второй стороны: ");
        double b = scanner.nextDouble();

        System.out.print("Введите длину третьей стороны: ");
        double c = scanner.nextDouble();

        if (isTriangleValid(a, b, c)) {
            double area = calculateArea(a, b, c);
            System.out.println("Площадь треугольника: " + area);
        } else {
            System.out.println("Треугольник с такими сторонами не существует");
        }

        scanner.close();
    }

    public static boolean isTriangleValid(double a, double b, double c) {
        return (a + b > c) && (a + c > b) && (b + c > a);
    }

    public static double calculateArea(double a, double b, double c) {
        double p = (a + b + c) / 2; // полупериметр
        return Math.sqrt(p * (p - a) * (p - b) * (p - c)); // площадь по формуле Герона
    }
}
