package Laba6.Annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** Определяет, включается ли класс или поле в строковое представление. */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.FIELD})
public @interface ToString {
    /** @return режим отображения; по умолчанию поле включается. */
    Mode value() default Mode.YES;
}
