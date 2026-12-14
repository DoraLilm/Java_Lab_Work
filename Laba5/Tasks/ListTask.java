package Laba5.Tasks;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

public class ListTask {
    private final String title;

    public ListTask() {
        this.title = "Удаление повторных элементов";
    }
    // Оставляет только первые вхождения элементов, сохраняя исходный порядок.
    public <T> List<T> keepFirstOccurrences(List<T> source) {
        if (source == null) {
            throw new IllegalArgumentException("Список не должен быть null.");
        }
        return new ArrayList<>(new LinkedHashSet<>(source));
    }

    @Override
    public String toString() {
        return title;
    }
}
