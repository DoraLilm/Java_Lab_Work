package Laba5.Patterns;

import Laba5.Models.Cat;

public class CountingCat implements Meowable {
    private final Cat cat;
    private int meowCount;

    public CountingCat(Cat cat) {
        if (cat == null) {
            throw new IllegalArgumentException("Кот не должен быть null.");
        }
        this.cat = cat;
        this.meowCount = 0;
    }

    @Override
    public void meow() {
        cat.meow();
        meowCount++;
    }

    public int getMeowCount() {
        return meowCount;
    }

    @Override
    public String toString() {
        return cat + ", количество мяуканий: " + meowCount;
    }
}
