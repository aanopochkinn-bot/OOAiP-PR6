package chast1;

import java.util.Arrays;
import java.util.Iterator;

// ПР6, часть 1, задание 3: создать свою коллекцию, такую же как ArrayList.
// MyArrayList хранит элементы в обычном массиве. Когда массив заполнен,
// создаётся новый массив в 1,5 раза больше и элементы копируются в него – так же делает ArrayList.
public class Zadanie3 {

    static class MyArrayList<E> implements Iterable<E> {
        private Object[] data = new Object[10];   // массив для элементов, сначала на 10 мест (как в ArrayList)
        private int size = 0;                     // сколько элементов реально лежит

        // добавить в конец
        void add(E element) {
            grow();
            data[size] = element;
            size++;
        }

        // добавить по индексу: элементы справа сдвигаются на 1
        void add(int index, E element) {
            if (index < 0 || index > size) throw new IndexOutOfBoundsException("Индекс: " + index);
            grow();
            for (int i = size; i > index; i--) {
                data[i] = data[i - 1];
            }
            data[index] = element;
            size++;
        }

        // взять элемент по индексу
        @SuppressWarnings("unchecked")
        E get(int index) {
            check(index);
            return (E) data[index];
        }

        // заменить элемент по индексу
        void set(int index, E element) {
            check(index);
            data[index] = element;
        }

        // удалить по индексу: элементы справа сдвигаются влево
        E remove(int index) {
            E old = get(index);
            for (int i = index; i < size - 1; i++) {
                data[i] = data[i + 1];
            }
            size--;
            data[size] = null;
            return old;
        }

        // удалить по значению; true – если элемент был
        boolean remove(E element) {
            int i = indexOf(element);
            if (i == -1) return false;
            remove(i);
            return true;
        }

        // номер первого такого элемента или -1
        int indexOf(E element) {
            for (int i = 0; i < size; i++) {
                if (data[i].equals(element)) return i;
            }
            return -1;
        }

        boolean contains(E element) { return indexOf(element) != -1; }
        int size() { return size; }
        boolean isEmpty() { return size == 0; }

        void clear() {
            data = new Object[10];
            size = 0;
        }

        // если массив заполнен – создаём больше и копируем
        private void grow() {
            if (size == data.length) {
                data = Arrays.copyOf(data, data.length + data.length / 2);
            }
        }

        private void check(int index) {
            if (index < 0 || index >= size) throw new IndexOutOfBoundsException("Индекс: " + index);
        }

        // чтобы список можно было перебирать в for-each
        public Iterator<E> iterator() {
            return new Iterator<E>() {
                int i = 0;
                public boolean hasNext() { return i < size; }
                public E next() { return get(i++); }
            };
        }

        // чтобы список печатался как [a, b, c]
        public String toString() {
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < size; i++) {
                if (i > 0) sb.append(", ");
                sb.append(data[i]);
            }
            return sb.append("]").toString();
        }
    }

    public static void main(String[] args) {
        // Повторяем тот же тест, что для ArrayList в задании 1
        MyArrayList<String> states = new MyArrayList<>();
        states.add("Германия");
        states.add("Франция");
        states.add("Великобритания");
        states.add("Испания");
        states.add(1, "Италия");
        System.out.println("После добавления: " + states);

        System.out.println("Элемент с индексом 1: " + states.get(1));
        states.set(1, "Дания");
        System.out.println("После set(1, \"Дания\"): " + states);
        System.out.println("В списке " + states.size() + " элементов");
        System.out.println("Есть ли Германия: " + states.contains("Германия"));
        System.out.println("Индекс Испании: " + states.indexOf("Испания"));

        System.out.println("Перебор списка:");
        for (String state : states) {
            System.out.println("  " + state);
        }

        states.remove("Германия");
        states.remove(0);
        System.out.println("После удаления Германии и элемента 0: " + states);

        // Проверка, что массив сам увеличивается: добавляем 100 чисел
        MyArrayList<Integer> numbers = new MyArrayList<>();
        for (int i = 1; i <= 100; i++) {
            numbers.add(i);
        }
        System.out.println("Добавлено 100 чисел, размер: " + numbers.size()
                + ", первое: " + numbers.get(0) + ", последнее: " + numbers.get(99));

        // Ошибка при неверном индексе
        try {
            numbers.get(500);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Ошибка при get(500): " + e.getMessage());
        }

        states.clear();
        System.out.println("После clear() список пуст: " + states.isEmpty());
    }
}
