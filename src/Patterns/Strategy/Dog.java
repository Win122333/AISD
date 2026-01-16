package Patterns.Strategy;

public class Dog extends Animal {
    Activity activity;
    @Override
    void getName() {
        System.out.println(name);
    }

    public Dog(String name, Activity activity) {
        super(name);
        this.activity = activity;
    }
}
