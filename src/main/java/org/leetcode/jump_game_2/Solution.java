package org.leetcode.jump_game_2;

import java.util.Arrays;
import java.util.List;

class Solution {
    public int jump(int[] nums) {
        if (nums.length == 1) return 0;

        List<Integer> integers = Arrays.stream(nums).boxed().toList();
        int jumps = 0;
        int i = 0;

        while (i < integers.size() - 1) {
            Integer n = integers.get(i);
            List<Integer> subList = integers.subList(i, Math.min(i + 1 + n, integers.size()));

            int highestPossibleIndex = 0;
            int nextI = 0;
            for (int j = 0; j < subList.size(); j++) {
                n = subList.get(j);
                if (i + j + n >= integers.size() - 1) {
                    nextI = j;
                    break;
                } else if ((i + j + n) > highestPossibleIndex) {
                    highestPossibleIndex = i + j + n;
                    nextI = j;
                }
            }
//            System.out.printf("subList: %s, i: %d, nextI: %d, highestPossibleIndex: %d\n", subList, i, nextI, highestPossibleIndex);

            if (nextI == 0) i = i + subList.get(nextI);
            else i += nextI;
            jumps++;
        }

        return jumps;
    }

    private int jumpGraph(int i, List<Integer> integers, int jumps, int minJump) {

        if (i == integers.size() - 1) return jumps;

        List<Integer> subList = integers.subList(i + 1, Math.min(i + 1 + integers.get(i), integers.size()));

        for (int k = 0; k < subList.size(); k++) {
            int pathJumps = jumpGraph(i + 1 + k, integers, jumps + 1, minJump);

            minJump = Math.min(minJump, pathJumps);
        }

        return minJump;
    }

    public int jumpGraph(int[] nums) {
        return jumpGraph(0, Arrays.stream(nums).boxed().toList(), 0, Integer.MAX_VALUE);
    }
}