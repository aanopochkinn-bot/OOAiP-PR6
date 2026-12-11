package chast2;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

// ПР6, часть 2, задание 3: заменить информацию в файле на введённую с клавиатуры.
// Показываем файл до замены, перезаписываем (append = false) и показываем после.
public class Zadanie3 {

    public static void main(String[] args) {
        System.out.println("Было в файле:");
        printFile("notes.txt");

        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите новый текст: ");
        String text = scanner.nextLine();

        try (FileWriter writer = new FileWriter("notes.txt", false)) {   // false – старое содержимое стирается
            writer.write(text + "\n");
        } catch (IOException ex) {
            System.out.println("Ошибка записи: " + ex.getMessage());
        }

        System.out.println("Стало в файле:");
        printFile("notes.txt");
    }

    // вывести файл на экран
    static void printFile(String name) {
        try (FileReader reader = new FileReader(name)) {
            int c;
            while ((c = reader.read()) != -1) {
                System.out.print((char) c);
            }
        } catch (IOException ex) {
            System.out.println("Ошибка чтения: " + ex.getMessage());
        }
    }
}
