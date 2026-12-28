package Laba6.Examples;

import Laba6.Annotations.Invoke;

/**
 * Демонстрирует работу аннотации @Invoke.
 * Содержит метод, который автоматически вызывается обработчиком.
 * И обычный метод, который не отмечен аннотацией.
 */
public class InvokeExample {
    private int callCount;

    /**
     * Создаёт объект InvokeExample и устанавливает начальное значение счётчика.
     */
    public InvokeExample() {
        callCount = 0;
    }

    /**
     * Увеличивает счётчик вызовов на единицу и выводит сообщение.
     * Метод отмечен аннотацией @Invoke и вызывается обработчиком автоматически.
     */
    @Invoke
    public void increaseCallCount() {
        callCount++;
        System.out.println("Метод с @Invoke выполнен.");
    }

    /**
     * Выводит сообщение в консоль.
     * Метод не отмечен аннотацией @Invoke и не вызывается обработчиком автоматически.
     */
    public void ordinaryMethod() {
        System.out.println("Обычный метод.");
    }

    /**
     * Возвращает количество выполненных вызовов метода increaseCallCount().
     *
     * @return текущее значение счётчика вызовов
     */
    public int getCallCount() {
        return callCount;
    }
}
