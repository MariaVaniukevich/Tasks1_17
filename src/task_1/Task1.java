package task_1;

import java.util.Scanner;

// Написать метод который вычисляет факториал введенного целого числа
// я сделала так, но знаю,что умножает у меня в обратном порядке 5 4 3 2 1 типа

public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введи целое число");
        int n = sc.nextInt();
        if (n < 0) {
            System.out.println("Число должно быть положительное");
        }
            else {
                long F = 1;
              for (int i = 1; i <= n; n--) {
                  F*=n; // F = F * n
              }
System.out.println("Факториал равен " + F);
            }
        }
    }
