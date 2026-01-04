package Stack;

import java.util.Arrays;
import java.util.Stack;

public class Solution1249 {
    public static String minRemoveToMakeValid(String s) {
        Stack<Integer> stack = new Stack<>();
        String[] arr = s.split("");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equals("(")) {
                stack.add(i);
                continue;
            }
            if (arr[i].equals(")")) {
                if (stack.empty()) {
                    arr[i] = "";
                }
                else {
                    stack.pop();
                }
            }
        }
        while (!stack.empty()) {
            arr[stack.pop()] = "";
        }
        return String.join("", arr);
    }

    public static void main(String[] args) {
        System.out.println(minRemoveToMakeValid("sda()(sdasdwd)wq"));
    }
}
