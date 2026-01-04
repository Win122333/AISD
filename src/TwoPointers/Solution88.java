package TwoPointers;

import java.util.Arrays;

public class Solution88 {
    public void merge(int[] arr1, int m, int[] arr2, int n) {
//        int[] ans = new int[m + n];
//
//        int i = 0;
//        int j = 0;
//        int c = 0;
//        while (i < m && j < n) {
//            if (nums1[i] < nums2[j]) {
//                ans[c] = nums1[i];
//                i++;
//                c++;
//            }
//            else {
//                ans[c] = nums2[j];
//                j++;
//                c++;
//            }
//        }
//        if (i < m) {
//            while (i < m) {
//                ans[c] = nums1[i];
//                c++;
//                i++;
//            }
//        }
//        if (j < n) {
//            while (j < n) {
//                ans[c] = nums2[j];
//                c++;
//                j++;
//            }
//        }
//        return ans;

        int i = 0;
        int j = 0;
        int temp = 0;
        while (i < arr1.length && j < n) {
            if (arr1[i] == 0) {
                if (temp != 0) {
                    if (temp < arr2[j]) {
                        arr1[i] = temp;
                        temp = 0;
                        i++;
                    }
                    else {
                        arr1[i] = arr2[j];
                        i++;
                        j++;
                    }
                }
                else {
                    arr1[i] = arr2[j];
                    i++;
                    j++;
                }
            }
            else if (arr1[i] <= arr2[j] || arr1[i] <= temp) {
                i++;
            }
            else {
                temp = arr1[i];
                arr1[i] = arr2[j];
                i++; j++;
                if (j < n) {
                    if (temp < arr2[j]) {
                        int t = temp;
                        temp = arr2[j];
                        arr2[j] = t;
                    }

                }

            }
        }
    }

    public static void main(String[] args) {
        Solution88 s = new Solution88();
        s.merge(new int[] {1,2,3,0,0,0}, 3, new int[] {2,5,6}, 3);
    }
}
