package TwoPointers;

import java.util.Arrays;
import java.util.stream.Collectors;

public class Solution1385 {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        if (arr1.length > arr2.length) {
            swap(arr1, arr2);
        }
        Arrays.sort(arr2);

        int ans = arr1.length;
        for (int i = 0; i < arr1.length; i++) {
            int bs = binarySearch(arr2, arr1[i] + d);
            if (Math.abs(arr2[bs] - arr1[i]) <= d) {
                ans--;
            }
        }
        return ans;
    }
    private void swap(int[] arr1, int[] arr2) {
        int[] temp = arr1;
        arr1 = arr2;
        arr2 = temp;
    }
    private int binarySearch(int[] arr, int target) {

        int l = 0;
        int r = arr.length;
        while (r - l > 1) {
            int c = (l + r) / 2;
            if (good(target, arr[c])) {
                l = c;
            }
            else {
                r = c;
            }
        }
        return l;
    }
    private boolean good(int target, int i) {
        return i <= target;
    }
}
