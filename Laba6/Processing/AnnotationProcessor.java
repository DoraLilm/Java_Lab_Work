package Laba6.Processing;

import Laba6.Annotations.Cache;
import Laba6.Annotations.Default;
import Laba6.Annotations.Invoke;
import Laba6.Annotations.Mode;
import Laba6.Annotations.ToString;
import Laba6.Annotations.Two;
import Laba6.Annotations.Validate;

import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Выполняет обработку пользовательских аннотаций с помощью Reflection API.
 * Позволяет находить аннотации у классов, полей и методов,
 * получать их значения и вызывать отмеченные методы.
 */
public class AnnotationProcessor {
    /**
     * Создаёт объект обработчика аннотаций.
     */
    public AnnotationProcessor() {
    }

    /**
     * Находит все методы объекта, отмеченные аннотацией @Invoke,
     * и вызывает их с помощью Reflection API.
     *
     * @param target объект, методы которого необходимо обработать
     * @return количество найденных и вызванных методов
     * @throws IllegalArgumentException если переданный объект равен null
     * @throws ReflectiveOperationException если произошла ошибка
     *         при получении доступа к методу или его вызове
     */
    public int invokeAnnotatedMethods(Object target) throws ReflectiveOperationException {
        if (target == null) {
            throw new IllegalArgumentException("Объект не должен быть null.");
        }
        int invoked = 0;
        for (Method method : target.getClass().getDeclaredMethods()) {
            if (method.isAnnotationPresent(Invoke.class)) {
                method.setAccessible(true);
                method.invoke(target);
                invoked++;
            }
        }
        return invoked;
    }

    /**
     * Получает тип данных, указанный в аннотации @Default.
     * Метод позволяет проверить наличие аннотации у класса или поля.
     *
     * @param element класс или поле, у которого необходимо получить аннотацию
     * @return класс, указанный в значении аннотации @Default
     * @throws IllegalArgumentException если элемент равен null
     *         или аннотация @Default отсутствует
     */
    public Class<?> getDefaultType(AnnotatedElement element) {
        if (element == null) {
            throw new IllegalArgumentException("Элемент не должен быть null.");
        }
        Default annotation = element.getAnnotation(Default.class);
        if (annotation == null) {
            throw new IllegalArgumentException("Аннотация @Default не найдена.");
        }
        return annotation.value();
    }

    /**
     * Формирует строковое представление объекта на основе его полей.
     * Поля с аннотацией @ToString(Mode.NO) исключаются из результата.
     * Остальные поля добавляются в строку.
     *
     * @param object объект, который необходимо преобразовать в строку
     * @return строковое представление объекта с его разрешёнными полями
     * @throws IllegalArgumentException если переданный объект равен null
     * @throws IllegalAccessException если невозможно получить значение поля
     */
    public String formatObject(Object object) throws IllegalAccessException {
        if (object == null) {
            throw new IllegalArgumentException("Объект не должен быть null.");
        }
        List<String> values = new ArrayList<>();
        for (Field field : object.getClass().getDeclaredFields()) {
            ToString annotation = field.getAnnotation(ToString.class);
            if (annotation != null && annotation.value() == Mode.NO) {
                continue;
            }
            field.setAccessible(true);
            values.add(field.getName() + "=" + field.get(object));
        }
        return object.getClass().getSimpleName() + "{" + String.join(", ", values) + "}";
    }

    /**
     * Получает список типов данных из аннотации @Validate,
     * установленной на указанном классе.
     *
     * @param type класс, у которого необходимо получить аннотацию
     * @return список классов, указанных в аннотации @Validate
     * @throws IllegalArgumentException если класс равен null,
     *         аннотация отсутствует или содержит пустой массив
     */
    public List<Class<?>> getValidatedTypes(Class<?> type) {
        if (type == null) {
            throw new IllegalArgumentException("Класс не должен быть null.");
        }
        Validate annotation = type.getAnnotation(Validate.class);
        if (annotation == null || annotation.value().length == 0) {
            throw new IllegalArgumentException("Список типов @Validate отсутствует или пуст.");
        }
        return Arrays.asList(annotation.value());
    }

    /**
     * Получает аннотацию @Two с её строковым и целочисленным значениями.
     *
     * @param type класс, у которого необходимо получить аннотацию
     * @return найденная аннотация @Two
     * @throws IllegalArgumentException если класс равен null
     *         или аннотация @Two отсутствует
     */
    public Two getTwoValues(Class<?> type) {
        if (type == null) {
            throw new IllegalArgumentException("Класс не должен быть null.");
        }
        Two annotation = type.getAnnotation(Two.class);
        if (annotation == null) {
            throw new IllegalArgumentException("Аннотация @Two не найдена.");
        }
        return annotation;
    }

    /**
     * Получает названия областей кеширования из аннотации @Cache.
     *
     * @param type класс, у которого необходимо получить аннотацию
     * @return список названий областей кеширования;
     *         если массив пустой, возвращается пустой список
     * @throws IllegalArgumentException если класс равен null
     *         или аннотация @Cache отсутствует
     */
    public List<String> getCacheAreas(Class<?> type) {
        if (type == null) {
            throw new IllegalArgumentException("Класс не должен быть null.");
        }
        Cache annotation = type.getAnnotation(Cache.class);
        if (annotation == null) {
            throw new IllegalArgumentException("Аннотация @Cache не найдена.");
        }
        return Arrays.asList(annotation.value());
    }
}
