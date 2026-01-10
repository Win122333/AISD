package Heap;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Solution274 {
    public int hIndex(int[] citations) {
        List<Integer> lst = new ArrayList<>();
        for (int i = 0; i < citations.length; i++) {
            lst.add(citations[i]);
        }
        lst.sort((a, b) -> b - a);
        for (int i = 0; i < citations.length; i++) {
            if (i >= lst.get(i)) {
                return i;
            }
        }
        return citations.length;
    }

    public static void main(String[] args) {
        Solution274 s = new Solution274();
        System.out.println(s.hIndex(new int[] {1, 3, 1}));
    }
}
