package Laba6.Test;

import Laba6.Examples.ToStringExample;
import Laba6.Processing.AnnotationProcessor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Проверяет строковое представление объекта с учётом @ToString. */
public class ToStringAnnotationTest {
    private AnnotationProcessor processor;
    private ToStringExample example;

    /** Подготавливает обработчик и тестовый объект перед каждым тестом. */
    @BeforeEach
    void setUp() {
        processor = new AnnotationProcessor();
        example = new ToStringExample("Анна", 20, "не показывать");
    }

    /** Проверяет включение обычных полей и исключение поля с Mode.NO.
     * @throws IllegalAccessException если поле невозможно прочитать
     */
    @Test
    void shouldIncludeAllowedFieldsAndExcludeModeNo() throws IllegalAccessException {
        String result = processor.formatObject(example);

        assertTrue(result.contains("name=Анна"));
        assertTrue(result.contains("age=20"));
        assertFalse(result.contains("secret"));
        assertFalse(result.contains("не показывать"));
    }
}
