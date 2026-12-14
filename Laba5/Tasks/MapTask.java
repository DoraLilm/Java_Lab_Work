package Laba5.Tasks;

import Laba5.Models.Athlete;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class MapTask {
    private final String title;

    public MapTask() {
        this.title = "Результаты многоборья";
    }

    public List<String> readAndRank(String fileName) throws IOException {
        if (fileName == null || fileName.isBlank()) {
            throw new IllegalArgumentException("Не указано имя файла.");
        }

        List<String> lines = Files.readAllLines(Path.of(fileName));
        if (lines.size() < 2) {
            throw new IllegalArgumentException("В файле недостаточно данных.");
        }

        int athleteCount = Integer.parseInt(lines.get(0).trim());
        int sportCount = Integer.parseInt(lines.get(1).trim());

        if (athleteCount < 1 || athleteCount >= 1000 || sportCount < 1) {
            throw new IllegalArgumentException("Некорректное количество спортсменов или видов спорта.");
        }
        if (lines.size() != athleteCount + 2) {
            throw new IllegalArgumentException("Количество строк не совпадает с N.");
        }

        List<Athlete> athletes = new ArrayList<>();
        for (int i = 2; i < lines.size(); i++) {
            String[] parts = lines.get(i).trim().split("\\s+");
            if (parts.length != sportCount + 2) {
                throw new IllegalArgumentException("Некорректная строка спортсмена: " + lines.get(i));
            }
            int[] scores = new int[sportCount];
            for (int j = 0; j < sportCount; j++) {
                scores[j] = Integer.parseInt(parts[j + 2]);
                if (scores[j] < 0) {
                    throw new IllegalArgumentException("Баллы не могут быть отрицательными.");
                }
            }
            athletes.add(new Athlete(parts[0], parts[1], scores));
        }

        Map<Integer, List<Athlete>> grouped = new TreeMap<>(Comparator.reverseOrder());
        for (Athlete athlete : athletes) {
            grouped.computeIfAbsent(athlete.getTotalScore(), k -> new ArrayList<>()).add(athlete);
        }

        List<String> result = new ArrayList<>();
        int place = 1; // место текущей группы

        for (Map.Entry<Integer, List<Athlete>> entry : grouped.entrySet()) {
            int total = entry.getKey();
            List<Athlete> group = entry.getValue();

            for (Athlete athlete : group) {
                result.add(athlete.getSurname() + " " + athlete.getName()
                        + " " + total + " " + place);
            }
            // следующее место пропускается на размер группы
            place += group.size();
        }
        return result;
    }

    @Override
    public String toString() {
        return title;
    }
}