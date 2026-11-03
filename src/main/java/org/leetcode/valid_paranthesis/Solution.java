package org.leetcode.valid_paranthesis;

import java.util.Map;

public class Solution {

    public boolean isValid(String s) {
        boolean isValid = true;

        Character[] stack = new Character[s.length()];
        int stackLength = 0;
        Map<Character, Character> openingBrackets = Map.of('(', ')', '[', ']', '{', '}');

        int i = 0;
        while (isValid && i < s.length()) {

            char c = s.charAt(i);

            Character openingBracket = openingBrackets.getOrDefault(c, null);
            if (openingBracket != null) {
                stack[stackLength++] = openingBracket;
            } else {
                if (stackLength == 0) return false;
                if (stack[stackLength - 1] != c) isValid = false;
                stackLength--;
            }
            i++;
        }

        return isValid && stackLength == 0;
    }
}
