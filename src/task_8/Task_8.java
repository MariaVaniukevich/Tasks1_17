package task_8;

//Среди чисел найти число-палиндром. Если таких чисел больше одного, найти второе.
public class Task_8 {
    public static void main(String[] args) {
        int[] numbers = {121, 344, 676, 88997, 2};
        // переберем каждый элемент массива
        for (int number : numbers) {
            // Проверяем, что число двузначное или больше
            if (number >= 10) {
                // Преобразуем число в строку
                String str = Integer.toString(number);
                // Создаем переменную для хранения обратной строки
                String reversedStr = "";

                // Обратная строка
                for (int i = str.length() - 1; i >= 0; i--) {
                    reversedStr += str.charAt(i);
                }
                // Проверяем, является ли число палиндромом
                if (str.equals(reversedStr)) {
                    System.out.println(number); // Выводим палиндром
                }
            }
        }
    }
}

