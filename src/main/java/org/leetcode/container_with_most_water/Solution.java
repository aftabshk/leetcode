package org.leetcode.container_with_most_water;

public class Solution {

    public int maxArea(int[] height) {
        int maxArea = 0;

        int left = 0;
        int right = height.length - 1;

        while (left < right) {
            int h1 = height[left];
            int h2 = height[right];
            maxArea = Math.max(maxArea, (right - left) * Math.min(h1, h2));
            if (h1 < h2) left++;
            else right--;
        }

        return maxArea;
    }
}
