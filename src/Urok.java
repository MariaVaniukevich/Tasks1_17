import java.util.Scanner;

public class Urok {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Введи число");
        String string = s.nextLine(); // метод для считывания с клавы
        System.out.println("Вы ввели " + string);
    }
}
