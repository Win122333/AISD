package Sorts;

import java.util.Arrays;

public class QuickSort {
    public int[] sortArray(int[] arr) {
        sort(arr, 0, arr.length - 1);
        return arr;
    }
    public void sort(int[] arr, int l, int r) {
        if (r - l <= 0) {
            return;
        }
        int pivot = (l + r) / 2;
        //ставлю pivot вместо r
        int t = arr[r];
        arr[r] = arr[pivot];
        arr[pivot] = t;
        int i = l;
        int j = r - 1;
        while (i - j != 1) {
            if (arr[i] <= arr[r]) {
                i++;
                continue;
            }
            if (arr[j] >= arr[r]) {
                j--;
                continue;
            }
            int tm232 = arr[i];
            arr[i] = arr[j];
            arr[j] = tm232;
            i++; j--;
        }
        int tm = arr[r];
        arr[r] = arr[i];
        arr[i] = tm;
        pivot = i;
        sort(arr, l, pivot - 1);
        sort(arr, pivot + 1, r);
    }

    public static void main(String[] args) {
        QuickSort s = new QuickSort();
        int[] arr = new int[] {32, 4, 52,1, 324, 24,1, 214, 5, 76, 4, 6346, 23, 235, 2452, 24, 5, 125, 12};
        s.sort(arr, 0 , arr.length - 1);
        System.out.println(Arrays.toString(arr));
    }
}
