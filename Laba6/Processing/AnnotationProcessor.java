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

/** Содержит обработчики всех аннотаций лабораторной работы. */
public class AnnotationProcessor {
    /** Создаёт обработчик аннотаций. */
    public AnnotationProcessor() {
    }

    /** Находит и вызывает все методы объекта с аннотацией @Invoke.
     * @param target объект, методы которого нужно обработать
     * @return количество вызванных методов
     * @throws IllegalArgumentException если объект равен null
     * @throws ReflectiveOperationException если метод нельзя получить или вызвать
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

    /** Возвращает тип по умолчанию из аннотации элемента.
     * @param element класс или поле для проверки
     * @return указанный класс
     * @throws IllegalArgumentException если элемент null или аннотация отсутствует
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

    /** Формирует строку из полей, не запрещённых аннотацией @ToString.
     * @param object объект для преобразования
     * @return строковое представление объекта
     * @throws IllegalArgumentException если объект равен null
     * @throws IllegalAccessException если невозможно прочитать значение поля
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

    /** Получает классы из аннотации @Validate.
     * @param type класс с аннотацией
     * @return список типов для проверки
     * @throws IllegalArgumentException если класс null, аннотация отсутствует или список пуст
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

    /** Читает значения аннотации @Two.
     * @param type класс с аннотацией
     * @return найденная аннотация
     * @throws IllegalArgumentException если класс null или аннотация отсутствует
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

    /** Получает имена областей кеширования из аннотации @Cache.
     * @param type класс с аннотацией
     * @return список имён областей; пустой список означает отсутствие областей
     * @throws IllegalArgumentException если класс null или аннотация отсутствует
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
