package Stack;

public class SolutionBalancedParantheses {
    public int solve(String A) {
        int count = 0;
        for (int i = 0; i < A.length(); i++) {
            if (count < 0 ) {
                return 0;
            }
            if (A.charAt(i) == '(') {
                count++;
                continue;
            }
            if (A.charAt(i) == ')') {
                count--;
                continue;
            }
        }
        return count==0?1:0;
    }
}
