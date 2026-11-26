
package Laba4.Main;

import Laba4.Functions.GenericMethods;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Task3Demo {
    private String title;

    public Task3Demo(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException(
                    "Название не должно быть пустым."
            );
        }

        this.title = title;
    }

    private static int maxArray(int[] values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException(
                    "Массив не должен быть пустым или null."
            );
        }

        int max = values[0];

        for (int value : values) {
            if (value > max) {
                max = value;
            }
        }

        return max;
    }

    private static boolean hasNoPositive(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException(
                    "Массив не должен быть null."
            );
        }

        for (int value : values) {
            if (value > 0) {
                return false;
            }
        }

        return true;
    }

    public static void run() {
        GenericMethods methods =
                new GenericMethods("Обобщённые методы");

        Task3Demo demo =
                new Task3Demo("Демонстрация задания 3");

        System.out.println(methods);
        System.out.println(demo);

        // Задание 3.1. Функция

        System.out.println();
        System.out.println(" Задание 3.1. Функция ");

        List<String> words = Arrays.asList(
                "qwerty", "asdfg", "zx"
        );

        List<Integer> lengths = GenericMethods.transform(
                words,
                word -> word.length()
        );

        System.out.println("Длины строк: " + lengths);

        List<Integer> numbers = Arrays.asList(1, -3, 7);

        List<Integer> absoluteValues =
                GenericMethods.transform(
                        numbers,
                        number -> Math.abs(number)
                );

        System.out.println("Модули чисел: " + absoluteValues);

        List<int[]> arrays = Arrays.asList(
                new int[]{1, 5, 3},
                new int[]{-4, -2, -8},
                new int[]{7, 2, 9}
        );

        List<Integer> maximums = GenericMethods.transform(
                arrays,
                array -> maxArray(array)
        );

        System.out.println("Максимумы массивов: " + maximums);

        // Задание 3.2. Фильтр

        System.out.println();
        System.out.println(" Задание 3.2. Фильтр ");

        List<String> longWords =
                GenericMethods.filterValues(
                        words,
                        word -> word.length() >= 3
                );

        System.out.println(
                "Строки длиной от 3 символов: " + longWords
        );

        List<Integer> nonPositive =
                GenericMethods.filterValues(
                        numbers,
                        number -> number <= 0
                );

        System.out.println(
                "Неположительные числа: " + nonPositive
        );

        List<int[]> arraysWithoutPositive =
                GenericMethods.filterValues(
                        arrays,
                        array -> hasNoPositive(array)
                );

        System.out.println(
                "Количество массивов без положительных чисел: "
                        + arraysWithoutPositive.size()
        );

        // Задание 3.3. Сокращение

        System.out.println();
        System.out.println(" Задание 3.3. Сокращение ");

        String joinedWords = GenericMethods.reduce(
                words,
                (first, second) -> first + second,
                ""
        );

        System.out.println(
                "Объединённая строка: " + joinedWords
        );

        Integer sum = GenericMethods.reduce(
                numbers,
                (first, second) -> first + second,
                0
        );

        System.out.println("Сумма чисел: " + sum);

        List<List<Integer>> groups = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5),
                Arrays.asList(6)
        );

        List<Integer> groupSizes =
                GenericMethods.transform(
                        groups,
                        group -> group.size()
                );

        Integer totalElements = GenericMethods.reduce(
                groupSizes,
                (first, second) -> first + second,
                0
        );

        System.out.println(
                "Общее количество элементов: " + totalElements
        );

        List<Integer> emptyList = new ArrayList<>();

        Integer emptySum = GenericMethods.reduce(
                emptyList,
                (first, second) -> first + second,
                0
        );

        System.out.println(
                "Сумма пустого списка: " + emptySum
        );

        // Задание 3.4. Коллекционирование

        System.out.println();
        System.out.println(
                " Задание 3.4. Коллекционирование "
        );

        List<List<Integer>> signGroups =
                GenericMethods.collectValues(
                        numbers,
                        () -> {
                            List<List<Integer>> result =
                                    new ArrayList<>();

                            result.add(new ArrayList<>());
                            result.add(new ArrayList<>());

                            return result;
                        },
                        (result, number) -> {
                            if (number > 0) {
                                result.get(0).add(number);
                            } else if (number < 0) {
                                result.get(1).add(number);
                            }
                        }
                );

        System.out.println(
                "Положительные и отрицательные числа: "
                        + signGroups
        );

        List<String> wordsForGroups = Arrays.asList(
                "qwerty", "asdfg", "zx", "qw"
        );

        Map<Integer, List<String>> lengthGroups =
                GenericMethods.collectValues(
                        wordsForGroups,
                        HashMap::new,
                        (result, word) -> result.computeIfAbsent(
                                word.length(),
                                key -> new ArrayList<>()
                        ).add(word)
                );

        System.out.println(
                "Группы строк по длине: " + lengthGroups
        );

        List<String> wordsWithDuplicates = Arrays.asList(
                "qwerty", "asdfg", "qwerty", "qw"
        );

        Set<String> uniqueWords =
                GenericMethods.collectValues(
                        wordsWithDuplicates,
                        LinkedHashSet::new,
                        (result, word) -> result.add(word)
                );

        System.out.println(
                "Уникальные строки: " + uniqueWords
        );
    }

    public static void main(String[] args) {
        run();
    }

    @Override
    public String toString() {
        return "Task3Demo{" +
                "title='" + title + '\'' +
                '}';
    }
}
