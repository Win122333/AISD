package Heap;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class Solution215 {
    public static int findKthLargest(int[] nums, int k) {
//        List<Integer> initialList = new ArrayList<>();
//        for (int i = 0; i < k; i++) {
//            initialList.add(nums[i]);
//        }
//        MinHeap h = new MinHeap(initialList);
//        h.heapify();
//
//        for (int i = k; i < nums.length; i++) {
//            if (h.peek() < nums[i]) {
//                h.add(nums[i]);
//                h.pop();
//            }
//        }
//        return h.peek();
        List<Integer> initialList = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            initialList.add(nums[i]);
        }
        PriorityQueue<Integer> heap = new PriorityQueue<>(initialList);
        for (int i = k; i < nums.length; i++) {
            if (heap.peek() < nums[i]) {
                heap.offer(nums[i]);
                heap.poll();
            }
        }
        return heap.peek();
    }

    public static void main(String[] args) {
        findKthLargest(new int[] {3,2,1,5,6,4}, 2);
        System.out.println();
    }
}
