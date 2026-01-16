package Patterns.Observer;

public class User implements Observer {
    private StringBuilder builder = new StringBuilder();

    @Override
    public void update(String val) {
        builder.append(val);
    }

    public String getBuilder() {
        return builder.toString();
    }
}
