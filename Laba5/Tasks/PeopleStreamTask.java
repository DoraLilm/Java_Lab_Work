package Laba5.Tasks;

import Laba5.Models.PersonRecord;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class PeopleStreamTask {
    private final String title;

    public PeopleStreamTask() {
        this.title = "Группировка людей по номерам";
    }

    public Map<Integer, List<String>> groupPeople(String fileName) throws IOException {
        if (fileName == null || fileName.isBlank()) {
            throw new IllegalArgumentException("Не указано имя файла.");
        }

        try (Stream<String> lines = Files.lines(Path.of(fileName))) {
            return lines
                    .filter(line -> !line.isBlank())
                    .map(PersonRecord::fromLine)
                    .filter(person -> person.getNumber() != null)
                    .collect(Collectors.groupingBy(
                            PersonRecord::getNumber,
                            TreeMap::new,
                            Collectors.mapping(PersonRecord::getName, Collectors.toList())
                    ));
        }
    }

    @Override
    public String toString() {
        return title;
    }
}