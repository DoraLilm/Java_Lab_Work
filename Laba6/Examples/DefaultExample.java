package Laba6.Examples;

import Laba6.Annotations.Default;

/** Демонстрирует аннотацию @Default на классе и поле. */
@Default(String.class)
public class DefaultExample {
    /** Поле с типом по умолчанию Integer. */
    @Default(Integer.class)
    private Object value;

    /** Создаёт пример с исходным значением. */
    public DefaultExample() {
        value = 25;
    }
}
