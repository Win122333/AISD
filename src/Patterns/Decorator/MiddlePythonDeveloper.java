package Patterns.Decorator;

public class MiddlePythonDeveloper extends DeveloperDecorator {
    public MiddlePythonDeveloper(Developer developer) {
        super(developer);
    }

    @Override
    public void makeJob() {
        super.makeJob();
        System.out.println(" middle python");
    }
}
