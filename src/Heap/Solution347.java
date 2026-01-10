package Heap;

import java.util.*;
import java.util.stream.Collectors;

public class Solution347 {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        List<Integer>[] freq = new List[nums.length];
        for (int i = 0; i < freq.length; i++) {
            freq[i] = new ArrayList<>();
        }
        List<Integer> ans = new ArrayList<>();
        map.forEach((x, z) -> freq[z].add(x));
        for (int i = freq.length - 1; i >= 0 ; i--) {
            for (int j = 0; j < freq[i].size(); j++) {
                if (k <= 0) {
                    return ans.stream().mapToInt(Integer::intValue).toArray();
                }
                ans.add(freq[i].get(j));
                k--;
            }
        }
        return ans.stream().mapToInt(Integer::intValue).toArray();
    }

    public static void main(String[] args) {
        Solution347 s = new Solution347();
        System.out.println(Arrays.toString(s.topKFrequent(new int[] {1}, 1)));
    }
}
