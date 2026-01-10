package Graph;

import java.util.ArrayList;
import java.util.List;

public class Solution210 {
    private boolean hasCycle(int curr, int[] colors, List<Integer>[] matr, List<Integer> lst) {
        if (colors[curr] == 1) return true;
        if (colors[curr] == 2) return false;
        colors[curr] = 1;

        for (int i = 0; i < matr[curr].size(); i++) {
            if (hasCycle(matr[curr].get(i), colors, matr, lst)) return true;
        }
        lst.add(curr);
        colors[curr] = 2;
        return false;
    }
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<Integer>[] matr = new List[numCourses];
        for (int i = 0; i < matr.length; i++) {
            matr[i] = new ArrayList<>();
        }
        int[] colors = new int[numCourses];
        List<Integer> lst = new ArrayList<>();
        for (int i = 0; i < prerequisites.length; i++) {
            matr[prerequisites[i][0]].add(prerequisites[i][1]);
        }
        for (int i = 0; i < numCourses; i++) {
            if (hasCycle(i, colors, matr, lst)) return new int[] {};
        }
        return lst.stream().mapToInt(Integer::intValue).toArray();
    }
}
