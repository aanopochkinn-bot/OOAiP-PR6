package chast1;

import java.util.ArrayList;

// ПР6, часть 1, задание 1: протестировать работу коллекции ArrayList.
// ArrayList – список на основе массива: размер не фиксирован, элементы хранятся по номерам (индексам) с 0.
public class Zadanie1 {

    public static void main(String[] args) {
        ArrayList<String> states = new ArrayList<>();   // список, в котором лежат только строки

        // add – добавить в конец
        states.add("Германия");
        states.add("Франция");
        states.add("Великобритания");
        states.add("Испания");
        states.add(1, "Италия");                         // add(индекс, элемент) – вставить на место 1
        System.out.println("После добавления: " + states);

        // get – взять элемент по индексу, set – заменить элемент по индексу
        System.out.println("Элемент с индексом 1: " + states.get(1));
        states.set(1, "Дания");
        System.out.println("После set(1, \"Дания\"): " + states);

        // size – сколько элементов
        System.out.println("В списке " + states.size() + " элементов");

        // contains – есть ли элемент; indexOf – на каком месте
        System.out.println("Есть ли Германия: " + states.contains("Германия"));
        System.out.println("Индекс Испании: " + states.indexOf("Испания"));
        System.out.println("Индекс Китая (его нет): " + states.indexOf("Китай"));

        // перебор циклом for-each
        System.out.println("Перебор списка:");
        for (String state : states) {
            System.out.println("  " + state);
        }

        // remove – удалить по значению или по индексу
        states.remove("Германия");
        states.remove(0);
        System.out.println("После удаления Германии и элемента 0: " + states);

        // toArray – превратить список в массив
        Object[] countries = states.toArray();
        System.out.println("Массив из списка, длина " + countries.length);

        // clear – очистить, isEmpty – пуст ли список
        states.clear();
        System.out.println("После clear() список пуст: " + states.isEmpty());
    }
}
