package Laba5.Models;

import java.util.Locale;

public class PersonRecord {
    private final String name;
    private final Integer number;

    public PersonRecord(String name, Integer number) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя не должно быть пустым.");
        }
        this.name = normalizeName(name);
        this.number = number;
    }

    private String normalizeName(String value) {
        String lower = value.trim().toLowerCase(Locale.ROOT);
        if (lower.isEmpty()) {
            throw new IllegalArgumentException("Имя не должно быть пустым.");
        }
        return lower.substring(0, 1).toUpperCase(Locale.ROOT) + lower.substring(1);
    }

    public String getName() {
        return name;
    }

    public Integer getNumber() {
        return number;
    }

    public static PersonRecord fromLine(String line) {
        if (line == null || line.isBlank() || !line.contains(":")) {
            throw new IllegalArgumentException("Некорректная строка: " + line);
        }

        String[] parts = line.split(":", 2);
        String name = parts[0].trim();
        String numberText = parts[1].trim();

        if (numberText.isEmpty()) {
            return new PersonRecord(name, null);
        }
        return new PersonRecord(name, Integer.parseInt(numberText));
    }

    @Override
    public String toString() {
        return name + ":" + number;
    }
}
