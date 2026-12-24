package Laba6.Examples;

import Laba6.Annotations.Mode;
import Laba6.Annotations.ToString;

/** Объект для демонстрации выборочного строкового представления. */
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

    /** Создаёт объект с указанными данными.
     * @param name имя объекта
     * @param age возраст объекта
     * @param secret значение, которое не должно отображаться
     */
    public ToStringExample(String name, int age, String secret) {
        this.name = name;
        this.age = age;
        this.secret = secret;
    }
}
