package Laba6.Annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Определяет области кеширования, связанные с классом.
 * Аннотация используется обработчиком для получения названий областей,
 * в которые необходимо сохранить данные.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Cache {

    /**
     * Возвращает названия областей кеширования.
     *
     * @return массив строк с названиями областей; по умолчанию пустой массив
     */
    String[] value() default {};
}