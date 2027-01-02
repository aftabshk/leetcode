package org.leetcode.min_ops_to_sort_permutation_3942_medium;

public class Solution {

    public int minOperations(int[] nums) {
        boolean isSortedInTwoHalves = true;
        int count = 0;
        int halfAt = 0;
        for (int i = 1; i < nums.length && isSortedInTwoHalves; i++) {
            if (nums[i] != nums[i - 1] + 1 && count < 1) {
                halfAt = i;
                count++;
            } else if (nums[i] != nums[i - 1] + 1) {
                isSortedInTwoHalves = false;
            }
        }

        if (isSortedInTwoHalves) {
            return Math.min(halfAt, (nums.length - halfAt) + 2);
        }

        boolean isReverseSortedInTwoHalves = true;
        count = 0;
        halfAt = 0;
        for (int i = 1; i < nums.length && isReverseSortedInTwoHalves; i++) {
            if (nums[i] != nums[i - 1] - 1 && count < 1) {
                halfAt = i;
                count++;
            } else if (nums[i] != nums[i - 1] - 1) {
                isReverseSortedInTwoHalves = false;
            }
        }

        if (isReverseSortedInTwoHalves) {
            return Math.min((nums.length - halfAt) + 1, halfAt + 1);
        }

        return -1;
    }
}
