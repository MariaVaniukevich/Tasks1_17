package task_6;

//Задать массив [ 1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1 ]
// пройти по нему циклом, и числа меньшие 6 умножить на 2;

import java.util.Arrays;

public class Task6 {
    public static void main(String[] args) {
        int[] arr1 = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        for (int i = 0; i < arr1.length; i++)
            if (arr1[i] < 6)
                arr1[i] = arr1[i] * 2;
        System.out.println(Arrays.toString(arr1));
            }
        }



