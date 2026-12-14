package Laba5.Tasks;

import Laba5.Models.Point;
import Laba5.Models.Polyline;
import java.util.List;
import java.util.stream.Collectors;

public class PointStreamTask {
    private final String title;

    public PointStreamTask() {
        this.title = "Обработка точек с помощью Stream API";
    }

    public Polyline createPolyline(List<Point> points) {
        if (points == null) {
            throw new IllegalArgumentException("Список точек не должен быть null.");
        }
        if (points.stream().anyMatch(p -> p == null)) {
            throw new IllegalArgumentException("Список точек не должен содержать null.");
        }

        List<Point> result = points.stream()
                .distinct()
                .sorted((first, second) -> Double.compare(first.getX(), second.getX()))
                .map(point -> new Point(point.getX(), Math.abs(point.getY())))
                .collect(Collectors.toList());

        return new Polyline(result);
    }

    @Override
    public String toString() {
        return title;
    }
}