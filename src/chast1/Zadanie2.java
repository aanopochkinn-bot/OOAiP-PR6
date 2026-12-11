package chast1;

import java.util.LinkedList;

// ПР6, часть 1, задание 2: протестировать работу коллекции LinkedList.
// LinkedList – связанный список: каждый элемент знает соседей,
// поэтому быстро добавлять и удалять в начале и в конце.
public class Zadanie2 {

    // Класс из методички: человек с именем
    static class Person {
        private String name;                 // поле: имя

        Person(String value) {               // конструктор
            name = value;
        }

        String getName() {                   // метод: вернуть имя
            return name;
        }
    }

    public static void main(String[] args) {
        LinkedList<String> states = new LinkedList<>();

        states.add("Германия");
        states.add("Франция");
        states.addLast("Великобритания");    // добавить в конец
        states.addFirst("Испания");          // добавить в начало
        states.add(1, "Италия");             // добавить по индексу 1
        System.out.println("После добавления: " + states);
        System.out.println("В списке " + states.size() + " элементов");

        System.out.println("Элемент с индексом 1: " + states.get(1));
        states.set(1, "Дания");
        System.out.println("После set(1, \"Дания\"): " + states);

        System.out.println("Первый: " + states.getFirst() + ", последний: " + states.getLast());
        System.out.println("Есть ли Германия: " + states.contains("Германия"));

        states.remove("Германия");
        states.removeFirst();                // удалить первый
        states.removeLast();                 // удалить последний
        System.out.println("После remove, removeFirst, removeLast: " + states);

        // Список объектов своего класса Person
        LinkedList<Person> people = new LinkedList<>();
        people.add(new Person("Mike"));
        people.addFirst(new Person("Tom"));
        people.addLast(new Person("Nick"));
        System.out.print("Люди: ");
        for (Person p : people) {
            System.out.print(p.getName() + " ");
        }
        System.out.println();

        people.remove(1);                    // удалить второй элемент (Mike)
        System.out.print("После remove(1): ");
        for (Person p : people) {
            System.out.print(p.getName() + " ");
        }
        System.out.println();

        Person first = people.getFirst();
        System.out.println("Первый человек: " + first.getName());
    }
}
