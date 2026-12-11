package chast2;

import java.io.FileReader;
import java.io.IOException;

// ПР6, часть 2, задание 2: вывести информацию из файла на экран.
// FileReader читает файл по одному символу; read() возвращает -1, когда файл закончился.
public class Zadanie2 {

    public static void main(String[] args) {
        System.out.println("Содержимое файла notes.txt:");
        try (FileReader reader = new FileReader("notes.txt")) {
            int c;
            while ((c = reader.read()) != -1) {
                System.out.print((char) c);      // число -> символ
            }
        } catch (IOException ex) {
            System.out.println("Ошибка чтения: " + ex.getMessage());
        }
    }
}
