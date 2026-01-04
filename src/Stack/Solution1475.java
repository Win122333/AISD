package Stack;

import java.util.Stack;

public class Solution1475 {
    public int[] finalPrices(int[] prices) {
        Stack<Integer[]> stack = new Stack<>();
        int[] ans = new int[prices.length];
        for (int i = 0; i < prices.length; i++) {
            if (stack.empty()) {
                stack.add(new Integer[]{prices[i], i});
                continue;
            }

            Integer[] el = stack.peek();
            while (el[0] > prices[i]) {
                ans[el[1]] = el[0] - prices[i];
                stack.pop();
                if (!stack.empty()) {
                    el = stack.peek();
                }
                else {
                    break;
                }
            }
            stack.add(new Integer[]{prices[i], i});
        }
        while (!stack.empty()) {
            Integer[] el = stack.pop();
            ans[el[1]] = el[0];
        }
        return ans;
    }
}
