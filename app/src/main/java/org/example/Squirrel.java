package org.example;

public class Squirrel {
    private final String name;

    public Squirrel(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Squirrel(" + name + ")";
    }
}
