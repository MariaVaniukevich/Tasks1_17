package task_13;

// Вывести на экран строку, которая представляет собой период длиной в неделю.
//Пример: 07 августа - 14 августа

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Task_13 {
    public static void main(String[] args) {
        LocalDate date1 = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMMM");
        String formatterDate1 = date1.format(formatter);
        LocalDate date2 = date1.plusWeeks(1);
        String formatterDate2 = date2.format(formatter);
        System.out.println(formatterDate1 + " - " + formatterDate2);
    }
}
