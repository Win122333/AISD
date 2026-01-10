package Sorts;

import java.util.Arrays;
import java.util.HashMap;

public class CountSort {
    public static int[] sortArray(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int offset = 50000;
        int[] arrOffset = new int[5 * 10000 * 2 + 2];
        for (int i = 0; i < arr.length; i++) {
            arrOffset[arr[i] + offset] += 1;
        }
        int c = 0;
        for (int i = 0; i < arrOffset.length; i++) {
            for (int j = 0; j < arrOffset[i]; j++, c++) {
                arr[c] = i - offset;
            }
        }
        return arr;
    }

    public static void main(String[] args) {
        int[] arr = new int[] {4, 12, 521, 5123, 12, 5, 325, 125, 674,56};
        System.out.println(Arrays.toString(sortArray(arr)));
    }
}
