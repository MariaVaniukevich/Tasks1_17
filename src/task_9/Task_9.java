package task_9;
import java.util.Arrays;

//Упорядочить и вывести числа в порядке возрастания (убывания) значений их длины.

public class Task_9 {
    public static void main(String[] args) {
        int[] numbers = {121, 344, 676, 88997, 2, 8977666};
        // Создаем массив для хранения отсортированных чисел
        Integer[] sortedNumbers = new Integer[numbers.length];

        // Копируем значения из массива выше в массив ниже
        for (int i = 0; i < numbers.length; i++) {
            sortedNumbers[i] = numbers[i];
        }

        // Сортируем массив по длине чисел
        Arrays.sort(sortedNumbers, (a, b) -> Integer.toString(a).length() - Integer.toString(b).length());

        // Выводим отсортированный массив
        System.out.println(Arrays.toString(sortedNumbers));
        }
    }

