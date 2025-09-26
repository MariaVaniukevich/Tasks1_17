package task_14;

//Дана строка s, состоящая из слов и пробелов. Верните длину последнего слова в строке.
//Слово — это максимальная подстрока, состоящая только из символов, не являющихся пробелами.

public class Task_14 {
    public static void main(String[] args) {
        String s =  "Три девицы под окном пряли поздно вечерком";
        String arrWords[] = s.split(" ");
        int x = arrWords.length-1;
        int lenthLastWord = arrWords[x].length();    System.out.println( "Длина последнего слова в строке - "+lenthLastWord);}
    }

