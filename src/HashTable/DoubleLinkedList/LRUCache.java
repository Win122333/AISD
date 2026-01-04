package HashTable.DoubleLinkedList;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;

public class LRUCache {
    int capacity;
    LinkedHashMap<Integer, Integer> map = new LinkedHashMap<>();

    public LRUCache(int capacity) {
        this.capacity = capacity;
    }

    public int get(int key) {
        if (map.containsKey(key)) {
            final int[] lstVal = new int[1];
            map.forEach((x, z) -> {
                if (x.equals(key)) {
                    lstVal[0] = z;
                }
            });
            map.remove(key);
            map.putLast(key, lstVal[0]);
            return lstVal[0];
        }
        else {
            return -1;
        }
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            map.put(key, value);
            get(key);
            return;
        }
        if (map.size() + 1 > capacity) {
            final int[] firstKey = new int[1];
            final boolean[] flag = {true};
            map.forEach((x, z) -> {
                if (flag[0]) {
                    firstKey[0] = x;
                     flag[0] = false;
                }
            });
            map.remove(firstKey[0]);
            map.putLast(key, value);
        }
        else {
            map.putLast(key, value);
        }
    }

    public static void main(String[] args) {
        LRUCacheB cache = new LRUCacheB(2);
        cache.put(1, 0);
        cache.put(2, 2);
        cache.get(1);
        cache.put(3, 3);
        cache.get(2);
        cache.put(4, 4);
        cache.get(1);
        System.out.println(cache.get(1));
        cache.get(3);
        cache.get(4);

        cache.map.forEach((x, z) -> {
            System.out.println(z);
        });
    }
}
