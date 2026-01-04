package Sorts;

import java.util.Arrays;

public class MergeSort {
    public int[] sort(int[] arr) {
        return mergeSort(arr, 0, arr.length - 1);
    }
    private int[] mergeSort(int[] arr, int l, int r) {
        if (r - l == 0) {
            return new int[] {arr[l]};
        }
        int c = (l + r) / 2;
        int[] ansLeft = mergeSort(arr, l, c);
        int[] ansRight = mergeSort(arr, c + 1, r);
        return merge(ansLeft, ansRight);
    }

    public int[] merge(int[] arr1, int[] arr2) {
        int i = 0; int j = 0; int c = 0;
        int[] ans = new int[arr1.length + arr2.length];

        while (j < arr2.length && i < arr1.length) {
            if (arr1[i] < arr2[j]) {
                ans[c] = arr1[i];
                i++;
            }
            else {
                ans[c] = arr2[j];
                j++;
            }
            c++;
        }
        while (i < arr1.length) {
            ans[c] = arr1[i];
            c++; i++;
        }
        while (j < arr2.length) {
            ans[c] = arr2[j];
            c++; j++;
        }
        return ans;
    }

    public static void main(String[] args) {
        MergeSort m = new MergeSort();
        System.out.println(Arrays.toString(m.merge(new int[] {1}, new int[] {3})));
        System.out.println(Arrays.toString(m.sort(new int[] {1, 3, 7, 20, 2, 33, 7, 6})));
    }
}
