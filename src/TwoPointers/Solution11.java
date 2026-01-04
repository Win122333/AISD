package TwoPointers;

public class Solution11 {
    public int maxArea(int[] height) {
        int i = 0;
        int j = height.length - 1;
        Integer mx = Integer.MIN_VALUE;

        while (i != j) {
            int minHeight = Math.min(height[i], height[j]);
            mx = Math.max(minHeight * (j - i), mx);

            if (height[i] < height[j]) {
                i++;
            }
            else {
                j--;
            }
        }
        return mx;
    }

    public static void main(String[] args) {
        Solution11 s = new Solution11();
        System.out.println(s.maxArea(new int[] {1,8,6,2,5,4,8,3,7}));
    }
}
