package Stack;

import java.util.Stack;

public class Solution151 {
    public String reverseWords(String s) {
        StringBuilder sb = new StringBuilder();
        Stack<String> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            if (Character.isSpaceChar(s.charAt(i)) && sb.isEmpty()) {
                continue;
            }
            if (Character.isSpaceChar(s.charAt(i))) {
                stack.push(sb.toString());
                sb.delete(0, sb.length());
                continue;
            }
            sb.append(s.charAt(i));
        }
        if (!sb.isEmpty()) {
            stack.push(sb.toString());
            sb.delete(0, sb.length());
        }
        while (!stack.empty()) {
            sb.append(stack.pop() + " ");
        }
        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }

}
