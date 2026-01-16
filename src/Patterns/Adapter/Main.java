package Patterns.Adapter;

import SlidingWindow.Solution567;
import SlidingWindow.Solution76;

public class Main {
    public static void main(String[] args) {
        Service s = new Adapter();
        s.doFirst();
        Solution76 s2 = new Solution76();
        s2.minWindow("ADOBECODEBANC", "ABC");
    }
}
