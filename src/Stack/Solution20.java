package Stack;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class Solution20 {
    public boolean isValid(String s) {
        Map<Character, Character> map = new HashMap<>(Map.of('{', '}', '[', ']', '(', ')'));
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '{'
                    || s.charAt(i) == '['
                    || s.charAt(i) == '(') {
                stack.add(s.charAt(i));
                continue;
            }
            if (stack.empty()) {
                return false;
            }
            if (map.get(stack.pop()) != s.charAt(i)) {
                return false;
            }
        }
        return stack.empty();
    }
}
