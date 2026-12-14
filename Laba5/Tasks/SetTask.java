package Laba5.Tasks;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SetTask {
    private final String title;

    public SetTask() {
        this.title = "Символы из слов с чётными номерами";
    }

    public Set<Character> getSymbols(String fileName) throws IOException {
        if (fileName == null || fileName.isBlank()) {
            throw new IllegalArgumentException("Не указано имя файла.");
        }

        String text = Files.readString(Path.of(fileName));
        Matcher matcher = Pattern.compile("\\p{L}+").matcher(text);
        Set<Character> symbols = new TreeSet<>();
        int wordNumber = 0;

        while (matcher.find()) {
            wordNumber++;
            if (wordNumber % 2 == 0) {
                String word = matcher.group();
                for (int i = 0; i < word.length(); i++) {
                    symbols.add(word.charAt(i));
                }
            }
        }
        return symbols;
    }

    @Override
    public String toString() {
        return title;
    }
}