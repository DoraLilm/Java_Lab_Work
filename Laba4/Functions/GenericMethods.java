
package Laba4.Functions;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class GenericMethods {
    private String title;

    public GenericMethods(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException(
                    "Название не должно быть пустым."
            );
        }

        this.title = title;
    }

    // Задание 3.1. Преобразование элементов списка
    public static <T, P> List<P> transform(
            List<T> source,
            Function<? super T, ? extends P> function
    ) {
        if (source == null || function == null) {
            throw new IllegalArgumentException(
                    "Список и функция не должны быть null."
            );
        }

        List<P> result = new ArrayList<>();

        for (T value : source) {
            result.add(function.apply(value));
        }

        return result;
    }

    // Задание 3.2. Фильтрация элементов списка
    public static <T> List<T> filterValues(
            List<T> source,
            Predicate<? super T> condition
    ) {
        if (source == null || condition == null) {
            throw new IllegalArgumentException(
                    "Список и условие не должны быть null."
            );
        }

        List<T> result = new ArrayList<>();

        for (T value : source) {
            if (condition.test(value)) {
                result.add(value);
            }
        }

        return result;
    }

    // Задание 3.3. Объединение элементов списка
    public static <T> T reduce(
            List<T> source,
            BinaryOperator<T> combiner,
            T identity
    ) {
        if (source == null || combiner == null || identity == null) {
            throw new IllegalArgumentException(
                    "Список, операция и начальное значение "
                            + "не должны быть null."
            );
        }

        T result = identity;

        for (T value : source) {
            result = combiner.apply(result, value);
        }

        return result;
    }

    // Задание 3.4. Создание результирующей коллекции
    public static <T, R> R collectValues(
            List<T> source,
            Supplier<R> factory,
            BiConsumer<R, ? super T> writer
    ) {
        if (source == null || factory == null || writer == null) {
            throw new IllegalArgumentException(
                    "Список, фабрика и способ добавления "
                            + "не должны быть null."
            );
        }

        R result = factory.get();

        if (result == null) {
            throw new IllegalStateException(
                    "Фабрика вернула null."
            );
        }

        for (T value : source) {
            writer.accept(result, value);
        }

        return result;
    }

    @Override
    public String toString() {
        return "GenericMethods{" +
                "title='" + title + '\'' +
                '}';
    }
}
