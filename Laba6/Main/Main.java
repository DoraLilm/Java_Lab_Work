package Laba6.Main;

import Laba6.Annotations.Two;
import Laba6.Examples.CacheExample;
import Laba6.Examples.DefaultExample;
import java.lang.reflect.Field;
import Laba6.Examples.EmptyCacheExample;
import Laba6.Examples.InvokeExample;
import Laba6.Examples.ToStringExample;
import Laba6.Examples.TwoExample;
import Laba6.Examples.ValidateExample;
import Laba6.Processing.AnnotationProcessor;
import Laba6.Processing.SimpleCache;

/**
 * Главный класс программы.
 * Демонстрирует работу всех шести пользовательских аннотаций:
 * @Invoke, @Default, @ToString, @Validate, @Two и @Cache.
 * Выводит результаты обработки аннотаций в консоль.
 */
public class Main {

    /**
     * Запускает демонстрацию пользовательских аннотаций
     * и работы простого кеша.
     *
     * @param args аргументы командной строки; в программе не используются
     * @throws Exception если возникает ошибка при обработке аннотаций,
     *         вызове методов или получении доступа к полям через Reflection API
     */
    public static void main(String[] args) throws Exception {
        AnnotationProcessor processor = new AnnotationProcessor();

        System.out.println("========== ЛАБОРАТОРНАЯ РАБОТА №6 ==========");

        System.out.println("\n1. Аннотация @Invoke");
        InvokeExample invokeExample = new InvokeExample();
        int invoked = processor.invokeAnnotatedMethods(invokeExample);
        System.out.println("Автоматически вызвано методов: " + invoked);
        System.out.println("Счётчик вызовов: " + invokeExample.getCallCount());

        System.out.println("\n2. Аннотация @Default");
        System.out.println("Тип по умолчанию для класса: " +
                processor.getDefaultType(DefaultExample.class).getSimpleName());
        Field defaultField = DefaultExample.class.getDeclaredField("value");
        System.out.println("Тип по умолчанию для поля: " +
                processor.getDefaultType(defaultField).getSimpleName());

        System.out.println("\n3. Аннотация @ToString");
        ToStringExample person = new ToStringExample("Анна", 20, "секрет");
        System.out.println(processor.formatObject(person));

        System.out.println("\n4. Аннотация @Validate");
        for (Class<?> type : processor.getValidatedTypes(ValidateExample.class)) {
            System.out.println("Тип для проверки: " + type.getSimpleName());
        }

        System.out.println("\n5. Аннотация @Two");
        Two two = processor.getTwoValues(TwoExample.class);
        System.out.println("first = " + two.first());
        System.out.println("second = " + two.second());

        System.out.println("\n6. Аннотация @Cache");
        System.out.println("Области кеширования: " + processor.getCacheAreas(CacheExample.class));
        System.out.println("Области для пустой аннотации: " +
                processor.getCacheAreas(EmptyCacheExample.class));

        SimpleCache cache = new SimpleCache();
        boolean saved = cache.putForAnnotatedAreas(
                new CacheExample(), "user-1", "Анна");
        boolean skipped = cache.putForAnnotatedAreas(
                new EmptyCacheExample(), "user-2", "Иван");

        System.out.println("Запись для CacheExample сохранена: " + saved);
        System.out.println("Запись для EmptyCacheExample сохранена: " + skipped);
        System.out.println("Значение в области users: " + cache.get("users", "user-1"));

        System.out.println("\n========== ДЕМОНСТРАЦИЯ ЗАВЕРШЕНА ==========");
    }
}