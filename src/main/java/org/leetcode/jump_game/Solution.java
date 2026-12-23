package org.leetcode.jump_game;

import java.util.HashMap;
import java.util.Map;

public class Solution {

//    private final Map<Integer, Boolean> memo = new HashMap<>();
//
//    private boolean canJump(int[] nums, int index) {
//        if (index >= (nums.length - 1)) return true;
//        if (nums[index] == 0) return false;
//        if (!memo.getOrDefault(index, true)) return false;
//
//        for (int jump = nums[index]; jump > 0; jump--) {
//            boolean b = canJump(nums, index + jump);
//            if (b) return true;
//            memo.putIfAbsent(index, false);
//        }
//
//        return false;
//    }
//
//    public boolean canJump(int[] nums) {
//        return canJump(nums, 0);
//    }

    /* The idea is to figure out in each iteration how far you can go. If you can't go any further then you are stuck*/
    public boolean canJump(int[] nums) {
        int canGoTill = 0;
        int i = 0;
        while (i <= canGoTill && canGoTill < (nums.length - 1)) {
            canGoTill = Math.max(canGoTill, i + nums[i]);
            i++;
        }

        return canGoTill >= (nums.length - 1);
    }
}
