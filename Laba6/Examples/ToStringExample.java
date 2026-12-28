package Laba6.Examples;

import Laba6.Annotations.Mode;
import Laba6.Annotations.ToString;

/**
 * Демонстрирует выборочное включение полей объекта в строковое представление.
 * Поле name включается явно, поле age включается по умолчанию,
 * а поле secret исключается с помощью Mode.NO.
 */
@ToString
public class ToStringExample {
    /** Имя включается в строку явно. */
    @ToString(Mode.YES)
    private final String name;
    /** Возраст включается, поскольку поле не имеет аннотации. */
    private final int age;
    /** Секретное значение исключается из строки. */
    @ToString(Mode.NO)
    private final String secret;

    /**
     * Создаёт объект ToStringExample с указанными значениями полей.
     *
     * @param name имя объекта
     * @param age возраст объекта
     * @param secret значение, которое не должно отображаться в строке
     */
    public ToStringExample(String name, int age, String secret) {
        this.name = name;
        this.age = age;
        this.secret = secret;
    }
}
