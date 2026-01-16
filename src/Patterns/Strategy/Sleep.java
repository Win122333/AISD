package Patterns.Strategy;

public class Sleep implements Activity {
    @Override
    public void doSomething() {
        System.out.println("doing sleep");
    }
}
