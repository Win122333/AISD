package HashTable;

import java.util.HashSet;
import java.util.Set;

public class Solution2657 {
    public int[] findThePrefixCommonArray(int[] A, int[] B) {
        int[] ans = new int[A.length];
        int c = 0;

        Set<Integer> setA = new HashSet<>();
        Set<Integer> setB = new HashSet<>();

        for (int i = 0; i < A.length; i++) {
            setA.add(A[i]);
            setB.add(B[i]);
            Set<Integer> setC = new HashSet<>(setA);
            setC.retainAll(setB);
            c = setC.size();
            ans[i] = c;
        }
        return ans;
    }
}
