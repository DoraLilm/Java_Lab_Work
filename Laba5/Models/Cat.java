package Laba5.Models;

public class Cat {
    private final String name;

    public Cat(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя кота не должно быть пустым.");
        }
        this.name = name.trim();
    }

    public String getName() {
        return name;
    }

    public void meow() {
        System.out.println(name + ": мяу!");
    }

    @Override
    public String toString() {
        return "кот: " + name;
    }
}
