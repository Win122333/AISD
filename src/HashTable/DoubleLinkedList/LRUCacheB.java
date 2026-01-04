package HashTable.DoubleLinkedList;

import java.util.HashMap;

public class LRUCacheB {
    int capacity;
    ListNode<Integer> head = null;
    ListNode<Integer> tail;
    HashMap<Integer, ListNode<Integer>> map = new HashMap<>();

    public LRUCacheB(int capacity) {
        this.capacity = capacity;
    }

    public int get(int key) {
        if (map.containsKey(key)) {
            ListNode<Integer> curr = map.get(key);
            Integer val = curr.value;

            if(curr.prev != null) {
                if (curr.next != null) {
                    curr.prev.next = curr.next;
                    curr.next.prev = curr.prev;
                }
                 else {
                     curr.prev.next = null;
                     tail = curr.prev;
                }
            }
            else {
                if (curr.next != null) {
                    curr.next.prev = null;
                    head = curr.next;
                }
            }

            tail.next = curr;
            curr.prev = tail;
            tail = curr;
            curr.next = null;
            return val;
        }
        else {
            return -1;
        }
    }

    public void put(int key, int value) {
        if (head == null) {
            ListNode<Integer> curr = new ListNode<>(value);
            head = curr;
            tail = curr;
            head.next = tail;
            tail.prev = head;
            map.put(key, curr);
            head.prev = null;
            return;
        }
        if (map.containsKey(key)) {
            map.get(key).value = value;
            map.put(key, map.get(key));
            get(key);
            return;
        }
        if (map.size() + 1 > capacity) {
            map.remove(head.value);
            head = head.next;
            ListNode<Integer> curr = new ListNode<>(value);
            head.prev = null;
            map.put(key, curr);
            tail.next = curr;
            curr.prev = tail;
            tail = curr;

        }
        else {
            ListNode<Integer> curr = new ListNode<>(value);
            map.put(key, curr);
            tail.next = curr;
            curr.prev = tail;
            tail = curr;
        }
//        if (map.size() + 1 > capacity) {
//            final int[] firstKey = new int[1];
//            final boolean[] flag = {true};
//            map.forEach((x, z) -> {
//                if (flag[0]) {
//                    firstKey[0] = x;
//                    flag[0] = false;
//                }
//            });
//            map.remove(firstKey[0]);
//            map.putLast(key, value);
//        }
//        else {
//            map.putLast(key, value);
//        }
    }
    public static class ListNode <T> {
        ListNode<T> next;
        ListNode<T> prev;
        T value;

        public ListNode(ListNode<T> next, ListNode<T> prev, T value) {
            this.next = next;
            this.prev = prev;
            this.value = value;
        }
        public ListNode(T value) {
            this.next = null;
            this.prev = null;
            this.value = value;
        }

        @Override
        public String toString() {
            return "ListNode{" +
                    "value=" + value +
                    '}';
        }
    }
}
