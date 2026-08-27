package org.leetcode.edit_distance;

import java.util.Objects;

public class Solution {

    public int minDistance(String word1, String word2) {
        int minDistance = 0;

        if ((word1 == null || word1.isEmpty()) && word2 != null) return word2.length();
        if ((word2 == null || word2.isEmpty()) && word1 != null) return word1.length();
        if (Objects.equals(word1, word2)) return 0;

        for (int i = 0; i < word2.length() && i < word1.length(); i++) {
            if (word1.charAt(i) != word2.charAt(i)) minDistance++;
        }

        minDistance = minDistance + Math.abs(word2.length() - word1.length());

        for (int i = 0; i < word2.length(); i++) {
            int removedCharsFromWord1 = 0;
            int removedCharsFromWord2 = 0;
            int distance = 0;

            for (int indexOfWord2 = i; indexOfWord2 < word2.length(); indexOfWord2++) {
                int indexOfWord1 = word1.indexOf(word2.charAt(indexOfWord2), removedCharsFromWord1);
                int availableCharsInW1 = indexOfWord1 - removedCharsFromWord1;
                int availableCharsInW2 = indexOfWord2 - removedCharsFromWord2;
                int dOp = 0;
                int rOp = 0;
                int iOp = 0;

                if (indexOfWord1 != -1 && availableCharsInW2 == 0 && availableCharsInW1 > 0) {
                    dOp = availableCharsInW1;
                    removedCharsFromWord1 = indexOfWord1 + 1;
                    removedCharsFromWord2 = indexOfWord2 + 1;
                } else if (indexOfWord1 != -1 && availableCharsInW2 == 0 && availableCharsInW1 == 0) {
                    removedCharsFromWord1 = indexOfWord1 + 1;
                    removedCharsFromWord2 = indexOfWord2 + 1;
                } else if (indexOfWord1 != -1 && availableCharsInW1 >= availableCharsInW2) {
                    rOp = availableCharsInW2;
                    dOp = availableCharsInW1 - availableCharsInW2;
                    removedCharsFromWord1 = indexOfWord1 + 1;
                    removedCharsFromWord2 = indexOfWord2 + 1;
                } else if (indexOfWord1 != -1) {
                    rOp = availableCharsInW1;
                    iOp = availableCharsInW2 - availableCharsInW1;
                    removedCharsFromWord1 = indexOfWord1 + 1;
                    removedCharsFromWord2 = indexOfWord2 + 1;
                }

                distance = distance + dOp + rOp + iOp;
            }

            int remainingCharactersFromW1 = word1.length() - removedCharsFromWord1;
            int remainingCharactersFromW2 = word2.length() - removedCharsFromWord2;

            distance = distance + Math.max(remainingCharactersFromW1, remainingCharactersFromW2);

            if (distance < minDistance) minDistance = distance;
        }

        return minDistance;
    }

    public static void main(String[] args) {

        System.out.println(new Solution().minDistance("horse", "ros"));
        System.out.println(new Solution().minDistance("intention", "execution"));
        System.out.println(new Solution().minDistance("abc", "avd"));
        System.out.println(new Solution().minDistance("abcd", "bvd"));
        System.out.println(new Solution().minDistance("a", "ab"));
        System.out.println(new Solution().minDistance("industry", "interest"));
        System.out.println(new Solution().minDistance("prosperity", "properties"));
    }

}
