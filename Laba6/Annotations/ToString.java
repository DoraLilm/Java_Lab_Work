package Laba6.Annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Определяет, должно ли поле или класс включаться в строковое представление.
 * Аннотация применяется к классам и полям и доступна во время выполнения.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.FIELD})
public @interface ToString {

    /**
     * Возвращает режим отображения элемента.
     *
     * @return значение YES, если элемент включается в строку,
     *         или NO, если элемент исключается; по умолчанию YES
     */
    Mode value() default Mode.YES;
}