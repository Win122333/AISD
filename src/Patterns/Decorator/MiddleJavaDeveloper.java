package Patterns.Decorator;

public class MiddleJavaDeveloper extends DeveloperDecorator {
    public MiddleJavaDeveloper(Developer developer) {
        super(developer);
    }

    @Override
    public void makeJob() {
        super.makeJob();
        System.out.println(" java middle");
    }
}
