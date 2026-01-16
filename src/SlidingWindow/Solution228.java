package SlidingWindow;

import java.util.ArrayList;
import java.util.List;

public class Solution228 {
    public List<String> summaryRanges(int[] nums) {
        int l = 0; int r = 0;
        List<String> ans = new ArrayList<>();
        while (l < nums.length) {
            while (r + 1 < nums.length && (nums[r + 1] - nums[r]) == 1) {
                r++;
            }
            if (r - l == 0) {
                ans.add(Integer.toString(nums[l]));
            }
            else {
                ans.add(nums[l] + "->" + nums[r]);
            }
            r++;
            l = r;
        }
        return ans;
    }
}
