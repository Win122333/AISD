package Backtracking;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Solution39 {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        HashSet<List<Integer>> ans = new HashSet<>();
        bruteforce(ans, target, 0, new ArrayList<>(), candidates);
        return ans.stream().toList();
    }
    private void bruteforce(HashSet<List<Integer>> ans, int target, int currSum, List<Integer> currPath, int[] arr) {
        if (currSum == target) {
            List<Integer> a = new ArrayList<>(List.copyOf(currPath));
            a.sort(Integer::compareTo);
            ans.add(a);
        }
        for (int x : arr) {
            if (currSum + x > target) continue;
            currSum += x;
            currPath.add(x);
            bruteforce(ans, target, currSum, currPath, arr);
            currSum -= x;
            currPath.remove((Object) x);
        }
    }
}
