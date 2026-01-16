package Patterns.Decorator;

public class DeveloperDecorator implements Developer {
    Developer developer;

    public DeveloperDecorator(Developer developer) {
        this.developer = developer;
    }

    @Override
    public void makeJob() {
        developer.makeJob();
    }
}
