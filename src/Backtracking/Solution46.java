package Backtracking;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Solution46 {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        bruteforce(new HashSet<>(), nums, ans, new ArrayList<>());
        return ans;
    }
    private void bruteforce(HashSet<Integer> prev, int[] nums, List<List<Integer>> ans, List<Integer> curr) {
        if (curr.size() >=  nums.length) {
            ans.add(List.copyOf(curr));
            return;
        }
        for (int num : nums) {
            if (prev.contains(num)) {
                continue;
            }
            prev.add(num);
            curr.add(num);
            bruteforce(prev, nums, ans, curr);
            prev.remove(num);
            curr.remove((Object) num);
        }
    }
}
