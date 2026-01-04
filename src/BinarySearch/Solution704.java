package BinarySearch;

public class Solution704 {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length;

        while (right - left > 1) {
            int center = (left + right) / 2;
            if (good(target, nums[center])) {
                left = center;
            }
            else {
                right = center;
            }
        }
        return nums[left] == target? left : -1;
    }
    private boolean good(int target, int i) {
        return i <= target;
    }
}
