package Patterns.Observer;

import SlidingWindow.Solution3;

public class Main {
    public static void main(String[] args) {
        Channel c = new Channel();
        User u = new User();
        c.registerObserver(u);
        c.notifyALl("13213");
        System.out.println(u.getBuilder());
    }
}
