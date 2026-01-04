package Sorts;

import java.util.Arrays;

public class BubbleSort {
    public int[] sortArray(int[] nums) {
        int swap = -1;
        int i = 0;
        while (swap != 0) {
            swap = 0;
            for (int j = 0; j < nums.length - i - 1; j++) {
                if (nums[j] > nums[j + 1]) {
                    swap++;
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                }
            }
            i++;
        }
        return nums;
    }

    public static void main(String[] args) {
        BubbleSort s = new BubbleSort();
        System.out.println(Arrays.toString(s.sortArray(new int[] {32, 4, 52,1, 24, 5, 125, 12})));
    }
}
