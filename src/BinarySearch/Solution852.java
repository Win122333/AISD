package BinarySearch;

public class Solution852 {
    public int peakIndexInMountainArray(int[] arr) {
        int r = arr.length;
        int l = 0;
        while (r - l > 1) {
            int c = (l + r) / 2;
            if (good(arr, c)) {
                l = c;
            }
            else {
                r = c;
            }
        }
        return l;
    }
    private boolean good(int[] arr, int i) {
        if (i - 1 == -1) {
            return true;
        }
        return arr[i - 1] <= arr[i];
    }

    public static void main(String[] args) {
        Solution852 s = new Solution852();
        System.out.println(s.peakIndexInMountainArray(new int[] {0, 2, 3, 4, 5, 23, 12, 5, 3}));
    }
}
