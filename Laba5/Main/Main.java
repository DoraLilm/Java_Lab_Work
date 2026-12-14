package Laba5.Main;

import Laba5.Models.Cat;
import Laba5.Models.Fraction;
import Laba5.Models.Point;
import Laba5.Patterns.CachedFraction;
import Laba5.Patterns.CountingCat;
import Laba5.Patterns.Meowable;
import Laba5.Tasks.ListTask;
import Laba5.Tasks.MapTask;
import Laba5.Tasks.MeowingTask;
import Laba5.Tasks.PeopleStreamTask;
import Laba5.Tasks.PointStreamTask;
import Laba5.Tasks.QueueTask;
import Laba5.Tasks.SetTask;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        demoFraction();
        demoMeowing();
        demoList();
        demoMap();
        demoSet();
        demoQueue();
        demoPointStream();
        demoPeopleStream();
    }

    private static void demoFraction() {
        System.out.println("\n Задание 1. Дробь ");
        Fraction fraction = new Fraction(3, -4);
        CachedFraction cached = new CachedFraction(fraction);

        System.out.println("Дробь: " + fraction);
        System.out.println("Вещественное значение: " + cached.getValue());
        System.out.println("Повторный запрос из кэша: " + cached.getValue());

        cached.setNumerator(5);
        System.out.println("После изменения числителя: " + cached.getValue());

        Fraction sameFraction = new Fraction(5, 4);
        System.out.println("Дроби равны: " + fraction.equals(sameFraction));
        System.out.println("Кэшируемая дробь: " + cached);
    }

    private static void demoMeowing() {
        System.out.println("\n Задание 2. Количество мяуканий ");
        Cat cat = new Cat("Барсик");
        CountingCat countingCat = new CountingCat(cat);

        List<Meowable> animals = Arrays.asList(
                countingCat, countingCat, countingCat
        );

        new MeowingTask().makeAllMeow(animals);
        System.out.println("Кот мяукнул раз: " +
                countingCat.getMeowCount());
    }

    private static void demoList() {
        System.out.println("\n Задание 3. Список ");
        List<Integer> numbers = Arrays.asList(
                4, 2, 4, 1, 2, 3, 1, 5, 3
        );

        ListTask task = new ListTask();
        System.out.println("Исходный список: " + numbers);
        System.out.println("После удаления повторов: " +
                task.keepFirstOccurrences(numbers));
    }

    private static void demoMap() {
        System.out.println("\n Задание 4. Результаты многоборья ");
        try {
            List<String> result =
                    new MapTask().readAndRank("athletes.txt");
            for (String line : result) {
                System.out.println(line);
            }
        } catch (Exception e) {
            System.out.println("Ошибка чтения результатов: " +
                    e.getMessage());
        }
    }

    private static void demoSet() {
        System.out.println("\n Задание 5. Множество ");
        try {
            Set<Character> symbols =
                    new SetTask().getSymbols("russian_text.txt");
            System.out.println("Символы из чётных слов: " + symbols);
        } catch (Exception e) {
            System.out.println("Ошибка чтения текста: " + e.getMessage());
        }
    }

    private static void demoQueue() {
        System.out.println("\n Задание 6. Очередь ");
        Queue<Integer> queue = new ArrayDeque<>(
                Arrays.asList(10, 20, 30, 40, 50)
        );

        System.out.println("Исходная очередь: " + queue);
        System.out.println("В обратном порядке: " +
                new QueueTask().reverse(queue));
    }

    private static void demoPointStream() {
        System.out.println("\n Задание 7.1. Поток точек ");
        List<Point> points = Arrays.asList(
                new Point(3, -4),
                new Point(1, 5),
                new Point(2, -3),
                new Point(1, 5),
                new Point(4, -2)
        );

        System.out.println("Исходные точки: " + points);
        System.out.println("Полученная ломаная: " +
                new PointStreamTask().createPolyline(points));
    }

    private static void demoPeopleStream() {
        System.out.println("\n Задание 7.2. Группировка людей ");
        try {
            Map<Integer, List<String>> groups =
                    new PeopleStreamTask().groupPeople("people.txt");
            System.out.println(groups);
        } catch (Exception e) {
            System.out.println("Ошибка чтения списка людей: " +
                    e.getMessage());
        }
    }
}
