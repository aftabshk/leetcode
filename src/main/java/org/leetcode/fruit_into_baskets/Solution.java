package org.leetcode.fruit_into_baskets;

import java.util.HashMap;
import java.util.Map;

public class Solution {

    public int totalFruit(int[] fruits) {
        int left = 0, right = 0;
        int maxLen = 0;
        Map<Integer, Integer> fruitTypeCounts = new HashMap<>();

        while (right < fruits.length) {
            int fruitType = fruits[right];
            if (fruitTypeCounts.size() < 2) {
                fruitTypeCounts.computeIfPresent(fruitType, (k, v) -> v + 1);
                fruitTypeCounts.putIfAbsent(fruitType, 1);
                maxLen = Math.max(maxLen, right - left + 1);
                right++;
            } else if (fruitTypeCounts.containsKey(fruitType)) {
                fruitTypeCounts.computeIfPresent(fruitType, (k, v) -> v + 1);
                maxLen = Math.max(maxLen, right - left + 1);
                right++;
            } else {
                fruitTypeCounts.compute(fruits[left], (k, v) -> v - 1);
                if (fruitTypeCounts.get(fruits[left]) == 0) fruitTypeCounts.remove(fruits[left]);
                left++;
            }
        }

        return maxLen;
    }
}
