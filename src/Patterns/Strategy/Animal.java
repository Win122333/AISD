package Patterns.Strategy;

public abstract class Animal {
    public String name;
    abstract void getName();

    public Animal(String name) {
        this.name = name;
    }
}
