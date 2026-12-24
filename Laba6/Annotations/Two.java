package Laba6.Annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** Хранит обязательные строковое и целочисленное значения. */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Two {
    /** @return строковое значение. */
    String first();

    /** @return целочисленное значение. */
    int second();
}
