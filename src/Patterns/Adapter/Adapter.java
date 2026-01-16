package Patterns.Adapter;

public class Adapter extends ServiceAnother implements Service {

    @Override
    public void doFirst() {
        doOne();
    }

    @Override
    public void doSecond() {
        doTwo();
    }

    @Override
    public void doThird() {
        doOne();
    }
}
