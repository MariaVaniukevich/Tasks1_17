package task_12;

// Дана строка "Август, Сумма расходов равна, 0 ₽, Сумма доходов равна, 0 ₽"
//Где Август - любой месяц, 0 - это суммы расходов / доходов. Сохранить в переменные значения расходов и доходов,
// вывести в консоль

public class Task_12 {
    public static void main(String[] args) {
        String str = "Август, Сумма расходов равна, 0 ₽, Сумма доходов равна, 0 ₽";
        // Индикаторы для хранения значений
        int expensesValue = 0;
        int incomeValue = 0;

        // Проверяем наличие фраз и извлекаем значения
        if (str.contains("Сумма расходов равна")) {
            String expensesPart = str.split("Сумма расходов равна")[1];
            expensesValue = Integer.parseInt(expensesPart.split(" ")[1].replace("₽", "").trim());
        }

        if (str.contains("Сумма доходов равна")) {
            String incomePart = str.split("Сумма доходов равна")[1];
            incomeValue = Integer.parseInt(incomePart.split(" ")[1].replace("₽", "").trim());
        }

        // Выводим значения в консоль
        System.out.println("Сумма расходов: " + expensesValue + " ₽");
        System.out.println("Сумма доходов: " + incomeValue + " ₽");
    }
}
