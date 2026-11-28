
package Laba4.Main;

import Laba4.Models.Box;
import Laba4.Models.Storage;
import Laba4.Tasks.BoxMethods;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static <T> T takeFromBox(Box<T> box) {
        return box.take();
    }

    public static <T> void showStorage(
            Storage<T> storage,
            T alternative
    ) {
        System.out.println(storage.getValue(alternative));
    }

    public static void main(String[] args) {

        // Задание 1.1. Обобщённая коробка
        System.out.println("\n Задание 1.1. Коробка ");

        Box<Integer> box = new Box<>();

        box.put(3);

        System.out.println(box);
        System.out.println(
                "Полученное значение: " + takeFromBox(box)
        );
        System.out.println("Коробка пуста: " + box.isEmpty());

        try {
            box.take();
        } catch (IllegalStateException e) {
            System.out.println("Проверка: " + e.getMessage());
        }

        box.put(5);

        try {
            box.put(10);
        } catch (IllegalStateException e) {
            System.out.println("Проверка: " + e.getMessage());
        }

        System.out.println(box);

        // Задание 1.2. Неизменяемое хранилище
        System.out.println("\n Задание 1.2. Хранилище ");

        Storage<Integer> emptyNumber = new Storage<>(null);
        Storage<Integer> number = new Storage<>(99);

        Storage<String> emptyString = new Storage<>(null);
        Storage<String> string = new Storage<>("hello");

        System.out.print("Число null, альтернатива 0: ");
        showStorage(emptyNumber, 0);

        System.out.print("Число 99, альтернатива -1: ");
        showStorage(number, -1);

        System.out.print("Строка null, альтернатива default: ");
        showStorage(emptyString, "default");

        System.out.print("Строка hello, альтернатива hello world: ");
        showStorage(string, "hello world");

        // Задание 2.2. Поиск максимума
        System.out.println("\n Задание 2.2. Максимум ");

        List<Box<? extends Number>> boxes = new ArrayList<>();

        Box<Integer> firstBox = new Box<>();
        firstBox.put(15);

        Box<Double> secondBox = new Box<>();
        secondBox.put(25.5);

        Box<Long> thirdBox = new Box<>();
        thirdBox.put(100L);

        boxes.add(firstBox);
        boxes.add(secondBox);
        boxes.add(thirdBox);

        System.out.println("Коробки: " + boxes);
        System.out.println(
                "Максимальное значение: "
                        + BoxMethods.findMaximum(boxes)
        );

        // Задание 3.1–3.4. Лямбда-выражения
        System.out.println("\n Задания 3.1–3.4. Лямбда-выражения ");

        Task3Demo.run();
    }
}
