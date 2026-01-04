package Stack;

import java.util.Arrays;
import java.util.Stack;

public class Solution739 {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer[]> stack = new Stack<>();
        int[] ans = new int[temperatures.length];
        for (int i = 0; i < temperatures.length; i++) {
            if (stack.empty()) {
                stack.add(new Integer[] {temperatures[i], i});
                continue;
            }

            Integer[] prevTemp = stack.peek();
            while (prevTemp[0] < temperatures[i]) {
                ans[prevTemp[1]] = i - prevTemp[1];
                stack.pop();
                if (stack.empty())
                    break;
                prevTemp = stack.peek();
            }
            stack.add(new Integer[]{temperatures[i], i});
        }
        return ans;
    }

    public static void main(String[] args) {
        Solution151 s = new Solution151();
        s.reverseWords("  hello world  ");
    }
}
