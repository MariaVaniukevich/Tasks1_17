package task_2;
import java.util.Scanner;

//Посчитать сумму цифр заданного НАТУРАЛЬНОГО числа

public class Task2 {
    public static void main(String[] args) {
        System.out.print("Введите число");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); //сохраняем введ число
        System.out.println("Сумма цифр введенного числа равна: " + sumDigits(n));
    }
    //второй метод
    public static int sumDigits(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10; //sum = sum + n % 10
            n /= 10;
        }
        return sum;
    }
}
