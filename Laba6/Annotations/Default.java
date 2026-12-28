package Laba6.Annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Указывает тип данных, используемый по умолчанию для класса или поля.
 * Значение аннотации считывается обработчиком с помощью Reflection API.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.FIELD})
public @interface Default {

    /**
     * Возвращает класс, указанный в качестве типа по умолчанию.
     *
     * @return объект Class с указанным типом
     */
    Class<?> value();
}