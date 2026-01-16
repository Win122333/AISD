package Patterns.Strategy;

public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog("Bob", new Sleep());
        dog.activity.doSomething();
    }
}
