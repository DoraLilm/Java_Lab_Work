package Laba5.Models;

import java.util.Arrays;

public class Athlete {
    private final String surname;
    private final String name;
    private final int[] scores;

    public Athlete(String surname, String name, int[] scores) {
        if (surname == null || surname.isBlank() ||
                name == null || name.isBlank() ||
                scores == null || scores.length == 0) {
            throw new IllegalArgumentException("Некорректные данные спортсмена.");
        }
        this.surname = surname;
        this.name = name;
        this.scores = Arrays.copyOf(scores, scores.length);
    }

    public String getSurname() {
        return surname;
    }

    public String getName() {
        return name;
    }

    public int getTotalScore() {
        int total = 0;
        for (int score : scores) {
            total += score;
        }
        return total;
    }

    @Override
    public String toString() {
        return surname + " " + name + " " +
                getTotalScore() + " " + Arrays.toString(scores);
    }
}
