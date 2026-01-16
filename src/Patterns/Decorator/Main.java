package Patterns.Decorator;

public class Main {
    public static void main(String[] args) {
        JavaDeveloper j = new JavaDeveloper();
        MiddleJavaDeveloper mj = new MiddleJavaDeveloper(j);
        MiddleJavaDeveloper mjj = new MiddleJavaDeveloper(mj);
        MiddlePythonDeveloper p = new MiddlePythonDeveloper(mjj);
        p.makeJob();
    }
}
