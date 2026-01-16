package Patterns.Observer;

import java.util.ArrayList;
import java.util.List;

public class Channel implements Subject {
    List<Observer> observers;

    public Channel(List<Observer> observers) {
        this.observers = observers;
    }

    public Channel() {
        observers = new ArrayList<>();
    }

    @Override
    public void registerObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyALl(String val) {
        observers.forEach((x) -> x.update(val));
    }
}
