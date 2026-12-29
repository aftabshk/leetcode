package org.leetcode.container_with_most_water_11_medium;

public class Solution {

    public int maxArea1(int[] height) {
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

    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int maxArea = Integer.MIN_VALUE;

        while (left < right) {
            int h = Math.min(height[left], height[right]);
            int w = right - left;
            int area = w * h;
            maxArea = Math.max(area, maxArea);

            if (height[left] > height[right]) right--;
            else left++;
        }

        return maxArea;
    }
}
