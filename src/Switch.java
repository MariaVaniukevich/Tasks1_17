import java.util.Scanner;

public class Switch {
    public static void main(String[] args) {
      Scanner scan = new Scanner(System.in);
      System.out.println("Введи возраст");
      int a = scan.nextInt(); // юзер введет возраст и мы его сохраним в этой переменной
        switch (a){
            case 10:
                System.out.println("ты школьник");
                break;
                case 20:
                    System.out.println("Ты студент");
                    break;
            default:
                System.out.println("Не подошел");
        }
    }
}



/* ВМЕСТО ЭТОЙ КОНСТРУКЦИИ
if(a == 10){
        System.out.println("ты школьник");
        }
                else if(a == 20){
        System.out.println("ты студент");
        }
                else{
                System.out.println("ты не подходишь");
        }
        */