package task_7;

// Вывести элементы массива в обратном порядке.

public class Task7 {
    public static void main(String[] args) {
        int[] arr = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        for (int i = arr.length - 1; i >= 0; i--){
            System.out.print(arr[i] + " ");}
    }
}

