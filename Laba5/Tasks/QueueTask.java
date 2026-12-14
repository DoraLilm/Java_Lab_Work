package Laba5.Tasks;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Queue;

public class QueueTask {
    private final String title;

    public QueueTask() {
        this.title = "Обратный порядок очереди";
    }

    public <T> List<T> reverse(Queue<T> queue) {
        if (queue == null || queue.isEmpty()) {
            throw new IllegalArgumentException("Очередь должна быть непустой.");
        }

        Deque<T> stack = new ArrayDeque<>();
        for (T value : queue) {
            if (value == null) {
                throw new IllegalArgumentException("Очередь не должна содержать null.");
            }
            stack.push(value);
        }

        List<T> result = new ArrayList<>();
        while (!stack.isEmpty()) {
            result.add(stack.pop());
        }
        return result;
    }

    @Override
    public String toString() {
        return title;
    }
}
