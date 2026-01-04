package Arrays;

import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Solution443 {
    public int compress(char[] chars) {
        List<String> arrayStr = new ArrayList<>();
        int counter = 0;
        String prev = "";
        for (int i = 0; i < chars.length; i++) {
            if (prev.isEmpty()) {
                prev = Character.toString(chars[i]);
                counter++;
            } else {
                if (prev.equals(Character.toString(chars[i]))) {
                    counter++;

                } else {
                    arrayStr.add(prev);
                    if (counter != 1) {
                        String strCount = Integer.toString(counter);
                        for (int j = 0; j < strCount.length(); j++) {
                            arrayStr.add(Character.toString(strCount.charAt(j)));
                        }
                    }
                    prev = Character.toString(chars[i]);
                    counter = 1;
                }

            }
        }
        arrayStr.add(prev);
        if (counter != 1) {
            String strCount = Integer.toString(counter);
            for (int j = 0; j < strCount.length(); j++) {
                arrayStr.add(Character.toString(strCount.charAt(j)));
            }
        }
        char[] ch = new char[arrayStr.size()];
        for (int i = 0; i < arrayStr.size(); i++) {
            ch[i] = arrayStr.get(i).charAt(0);
        }
        return arrayStr.size();
    }

    public static void main(String[] args) {
    }
}
