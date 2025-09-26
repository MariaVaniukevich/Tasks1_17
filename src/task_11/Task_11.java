package task_11;

//Написать код, который создаст, а затем отловит ArrayIndexOutOfBoundsException.
// 1. сама вирт машина генерит исключения
// 2. мы пишем код и в результате кода произошла ошибка
// 3. мы сами в ручную генерим исключ
public class Task_11 {
    public static void main(String[] args) {
      int numbers [] = new int [4];
        try {
         numbers [2] = 190;
            System.out.println("Вы попали в пределы массива");
        }
        catch (ArrayIndexOutOfBoundsException exception) {
            System.out.println("Вы вышли за пределы массива");
        }
    }
       }
// try попытка выполнения кода из этого блока. Если произошла ошибка, то идем в catch
// сами пишем специально, чтобы не закрылась аварийно программа