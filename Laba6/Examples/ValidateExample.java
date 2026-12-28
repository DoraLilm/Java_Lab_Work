package Laba6.Examples;

import Laba6.Annotations.Validate;

/**
 * Демонстрирует использование аннотации @Validate.
 * Содержит список типов String, Integer и Double,
 * которые получает обработчик.
 */
@Validate({String.class, Integer.class, Double.class})
public class ValidateExample {
}