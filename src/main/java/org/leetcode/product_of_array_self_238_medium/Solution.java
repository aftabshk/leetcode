package org.leetcode.product_of_array_self_238_medium;

import java.util.HashMap;
import java.util.Map;

public class Solution {

    private int backtrack(Integer index,
                          Integer forwardMultiplication,
                          int[] nums,
                          Map<Integer, Integer> forward,
                          Map<Integer, Integer> backward) {

        if (index == nums.length - 1) {
            backward.put(index, nums[index]);
            return nums[index];
        }

        forward.put(index, forwardMultiplication);
        int b = backtrack(index + 1, forwardMultiplication * nums[index + 1], nums, forward, backward);
        backward.put(index, nums[index] * b);

        return nums[index] * b;
    }

    private int forwardTo(int i, Map<Integer, Integer> forward) {
        if (i == 0) return 1;

        return forward.get(i - 1);
    }

    private int backwardTo(int i, Map<Integer, Integer> backward) {
        if (i == backward.size() - 1) return 1;

        return backward.get(i + 1);
    }

    public int[] productExceptSelf(int[] nums) {
        HashMap<Integer, Integer> forward = new HashMap<>();
        HashMap<Integer, Integer> backward = new HashMap<>();
        backtrack(0, nums[0], nums, forward, backward);

        int[] result = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            result[i] = forwardTo(i, forward) * backwardTo(i, backward);
        }

        return result;
    }
}
