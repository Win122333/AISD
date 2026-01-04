package TwoPointers;

import java.util.ArrayList;
import java.util.List;

public class SolutionFinSameValues {
    public static List<Integer> findSame(List<Integer> arr1, List<Integer> arr2) {
        if (arr2.size() > arr1.size()) {
            swap(arr1, arr2);
        }
        int i = 0;
        int j = 0;
        List<Integer> lst = new ArrayList<>();
        while (i < arr1.size() && j < arr2.size()) {
            if (!arr1.get(i).equals(arr2.get(j)) && arr1.get(i) < arr2.get(j)) {
                i++;
            }
            else {
                if (arr1.get(i).equals(arr2.get(j))) {
                    lst.add(arr1.get(i));
                    i++;
                }
                j++;
            }
        }
        return lst;
    }

    private static void swap(List<Integer> arr1, List<Integer> arr2) {
        List<Integer> temp = arr1;
        arr1 = arr2;
        arr2 = temp;
    }

    public static void main(String[] args) {
        System.out.println(findSame(List.of(1, 2, 3, 5, 6, 7, 8, 12), List.of(1, 2, 6, 7, 8, 12, 25, 46 , 236, 2364)));
    }
}
