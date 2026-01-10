package Graph;

import java.util.ArrayList;
import java.util.List;

public class Solution207 {
    private boolean hasCycle(int curr, int[] colors, List<Integer>[] matr) {
        if (colors[curr] == 1) return true;
        if (colors[curr] == 2) return false;
        colors[curr] = 1;

        for (int i = 0; i < matr[curr].size(); i++) {
            if (hasCycle(matr[curr].get(i), colors, matr)) return true;
        }
        colors[curr] = 2;
        return false;
    }
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<Integer>[] matr = new List[numCourses];
        for (int i = 0; i < matr.length; i++) {
            matr[i] = new ArrayList<>();
        }
        int[] colors = new int[numCourses];
        for (int i = 0; i < prerequisites.length; i++) {
            matr[prerequisites[i][0]].add(prerequisites[i][1]);
        }
        for (int i = 0; i < matr.length; i++) {
            for (int j = 0; j < matr[i].size(); j++) {
                if (hasCycle(matr[i].get(j), colors, matr)) return false;
            }
        }
        return true;
    }
}
