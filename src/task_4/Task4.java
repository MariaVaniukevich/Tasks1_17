package task_4;

import java.util.Scanner;

// Написать метод, принимающий на вход два целых числа и проверяющий,
// что их сумма лежит в пределах от 10 до 20 (включительно),
// если да – вернуть true, в противном случае – false

public class Task4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите первое целое число ");
        int a = scanner.nextInt();

        System.out.print("Введите второе целое число ");
        int b = scanner.nextInt();

        boolean result = isSum(a, b);
        System.out.println("Результат: " + result);

        scanner.close();
    }

    public static boolean isSum(int a, int b) {
        int sum = a + b;
        return sum >= 10 && sum <= 20;
    }
}




