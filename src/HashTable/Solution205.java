package HashTable;

import java.util.HashMap;

public class Solution205 {
    public boolean isIsomorphic(String s, String t) {
        HashMap<Character, Character> sT = new HashMap<>();
        HashMap<Character, Character> tS = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            Character currCharS = s.charAt(i);
            Character currCharT = t.charAt(i);
            if (sT.containsKey(currCharS) && sT.get(currCharS).equals(t.charAt(i))) {
                return false;
            }
            if (tS.containsKey(currCharT) && tS.get(currCharT).equals(s.charAt(i))) {
                return false;
            }
            sT.put(currCharS, t.charAt(i));
            tS.put(currCharT, s.charAt(i));
        }
        return true;
    }
}
