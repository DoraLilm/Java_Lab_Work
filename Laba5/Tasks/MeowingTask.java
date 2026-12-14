package Laba5.Tasks;

import Laba5.Patterns.Meowable;
import java.util.List;

public class MeowingTask {
    private final String title;

    public MeowingTask() {
        this.title = "Вызов мяуканья";
    }
    // Вызывает мяуканье у каждого объекта из списка.
    public void makeAllMeow(List<? extends Meowable> animals) {
        if (animals == null) {
            throw new IllegalArgumentException("Список не должен быть null.");
        }
        for (Meowable animal : animals) {
            if (animal == null) {
                throw new IllegalArgumentException("В списке найден null.");
            }
            animal.meow();
        }
    }

    @Override
    public String toString() {
        return title;
    }
}
