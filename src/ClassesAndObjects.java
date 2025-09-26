public class ClassesAndObjects {
    public static void main(String[] args) {

        Person person1 = new Person();
        person1.name = "John";
        person1.age = 18;

        Person person2 = new Person();
        person2.name = "Jane";
        person2.age = 19;

        System.out.println("Меня зовут " + person1.name + " мне " + person1.age + " лет");
    }
}

class Person {
    String name;
    int age;
}

//публичный класс м.б. только один
//имя публичного класса соотв-ест имени файла джава
//у класса м.б. 1.данные (поля) 2. действия (методы)