package org.leetcode.fruit_into_baskets;

public class Solution {

    public int totalFruit(int[] fruits) {
        int left = 0, right = 0;
        int maxLen = 0;
        int typesOfFruitsAdded = 0;
        int[] fruitTypeCounts = new int[fruits.length];

        while (right < fruits.length) {
            int fruitType = fruits[right];
            if (typesOfFruitsAdded < 2) {
                if (fruitTypeCounts[fruitType] == 0) {
                    fruitTypeCounts[fruitType] = 1;
                    typesOfFruitsAdded++;
                } else {
                    fruitTypeCounts[fruitType] = fruitTypeCounts[fruitType] + 1;
                }
                maxLen = Math.max(maxLen, right - left + 1);
                right++;
            } else if (fruitTypeCounts[fruitType] != 0) {
                fruitTypeCounts[fruitType] = fruitTypeCounts[fruitType] + 1;
                maxLen = Math.max(maxLen, right - left + 1);
                right++;
            } else {
                int leftFruitType = fruits[left];
                fruitTypeCounts[leftFruitType] = fruitTypeCounts[leftFruitType] - 1;
                if (fruitTypeCounts[leftFruitType] == 0) {
                    typesOfFruitsAdded--;
                }
                left++;
            }
        }

        return maxLen;
    }
}
