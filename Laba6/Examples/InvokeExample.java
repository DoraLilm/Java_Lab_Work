package Laba6.Examples;

import Laba6.Annotations.Invoke;

/** Демонстрирует автоматический вызов методов, отмеченных @Invoke. */
public class InvokeExample {
    private int callCount;

    /** Создаёт объект с нулевым счётчиком вызовов. */
    public InvokeExample() {
        callCount = 0;
    }

    /** Увеличивает счётчик; метод будет вызван обработчиком. */
    @Invoke
    public void increaseCallCount() {
        callCount++;
        System.out.println("Метод с @Invoke выполнен.");
    }

    /** Выводит сообщение, но не вызывается обработчиком автоматически. */
    public void ordinaryMethod() {
        System.out.println("Обычный метод.");
    }

    /** Возвращает число автоматических вызовов.
     * @return количество вызовов метода с @Invoke
     */
    public int getCallCount() {
        return callCount;
    }
}
