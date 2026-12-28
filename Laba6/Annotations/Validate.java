package Laba6.Annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Хранит список типов данных, которые необходимо проверить.
 * Аннотация может применяться к классам и другим аннотациям.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
public @interface Validate {

    /**
     * Возвращает массив классов, указанных для проверки.
     *
     * @return массив объектов Class с типами данных
     */
    Class<?>[] value();
}