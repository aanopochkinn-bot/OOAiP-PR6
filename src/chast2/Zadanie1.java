package chast2;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

// ПР6, часть 2, задание 1: записать в файл информацию, введённую с клавиатуры.
// FileWriter("notes.txt", false) – false значит «перезаписать файл», файл создаётся, если его нет.
public class Zadanie1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите текст для записи в файл: ");
        String text = scanner.nextLine();

        // try-with-resources: файл закроется сам после блока
        try (FileWriter writer = new FileWriter("notes.txt", false)) {
            writer.write(text);
            writer.append('\n');
            System.out.println("Текст записан в файл notes.txt");
        } catch (IOException ex) {
            System.out.println("Ошибка записи: " + ex.getMessage());
        }
    }
}
