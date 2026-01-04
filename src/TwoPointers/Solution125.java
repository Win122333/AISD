package TwoPointers;

import javax.xml.stream.events.Characters;

public class Solution125 {
    public boolean isPalindrome(String s) {
        int i = 0;
        int j = s.length() - 1;

        while (i <= j) {
            if (!isAlpNumeric(s.charAt(i))) {
                i++;
                continue;
            }
            if (!isAlpNumeric(s.charAt(j))) {
                j--;
                continue;
            }
            if (Character.getNumericValue(s.charAt(i)) != Character.getNumericValue(s.charAt(j))) {
                return false;
            }
            i++; j--;
        }
        return true;
    }
    private boolean isAlpNumeric(char c) {
        return ((int) 'a' <= (int) c && (int) 'z' >= (int) c)
                || ((int) 'A' <= (int) c && (int) 'Z' >= c)
                || ((int) '0' <= (int) c && (int) '9' >= c);
    }

    public static void main(String[] args) {
        Solution125 s = new Solution125();
        System.out.println(s.isPalindrome("A man, a plan, a canal: Panama"));
    }
}
