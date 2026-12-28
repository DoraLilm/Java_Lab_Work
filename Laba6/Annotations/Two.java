package Laba6.Annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Хранит два значения: строковое и целочисленное.
 * Аннотация применяется к классам и доступна во время выполнения программы.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Two {

    /**
     * Возвращает строковое значение аннотации.
     *
     * @return строковое значение
     */
    String first();

    /**
     * Возвращает целочисленное значение аннотации.
     *
     * @return целочисленное значение
     */
    int second();
}