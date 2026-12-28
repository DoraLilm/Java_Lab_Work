package Laba6.Examples;

import Laba6.Annotations.Default;

/**
 * Демонстрирует применение аннотации @Default к классу и полю.
 * Для класса указан тип String, а для поля value — тип Integer.
 */
@Default(String.class)
public class DefaultExample {

    /** Поле, для которого указан тип по умолчанию Integer. */
    @Default(Integer.class)
    private Object value;

    /**
     * Создаёт объект DefaultExample и устанавливает начальное значение поля value.
     */
    public DefaultExample() {
        value = 25;
    }
}