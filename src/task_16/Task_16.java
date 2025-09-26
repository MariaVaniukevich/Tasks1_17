package task_16;

//Дано три разных целых числа. Реализовать лямбда-выражение,
// которое находит наибольшее из этих трех чисел и выводит в консоль

import java.util.function.BinaryOperator;

public class Task_16 {
    public static void main(String[] args) {
        BinaryOperator<Integer> findMax = (a, b) -> Math.max(a, b);

        int a = 10;
        int b = 20;
        int c = 1;

        int maxOfTwoNumbers = findMax.apply(a, b);
        int maxOfAllNumbers = findMax.apply(maxOfTwoNumbers, c);

        System.out.println(maxOfAllNumbers);
    }
}
