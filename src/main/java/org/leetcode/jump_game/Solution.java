package org.leetcode.jump_game;

import java.util.HashMap;
import java.util.Map;

public class Solution {

    private final Map<Integer, Boolean> memo = new HashMap<>();

    private boolean canJump(int[] nums, int index) {
        if (index >= (nums.length - 1)) return true;
        if (nums[index] == 0) return false;
        if (!memo.getOrDefault(index, true)) return false;

        for (int jump = nums[index]; jump > 0; jump--) {
            boolean b = canJump(nums, index + jump);
            if (b) return true;
            memo.putIfAbsent(index, false);
        }

        return false;
    }

    public boolean canJump(int[] nums) {
        return canJump(nums, 0);
    }

//    public int farthestJump(int[] nums, int index) {
//        while (index < nums.length && nums[index] != 0) {
//            index = index + nums[index];
//        }
//
//        return index;
//    }
//
//    public boolean canJump(int[] nums) {
//
//        int i = 0;
//        while (i < nums.length && nums[i] > 0) {
//            int farthest = farthestJump(nums, i);
//
//            if (farthest >= (nums.length - 1)) return true;
//            else memo.put(i, false);
//            i++;
//        }
//
//        return false;
//    }
}
