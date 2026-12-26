package org.leetcode.permutations_46_Medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution {

    public List<List<Integer>> permute(Integer index, List<Integer> perm1, List<List<Integer>> result, int[] nums) {
        if (index == perm1.size() - 1) {
            result.add(new ArrayList<>(perm1));
            return result;
        }

        List<Integer> perm2 = new ArrayList<>(perm1);
        for (int i = index; i < perm1.size(); i++) {
            permute(index + 1, perm2, result, nums);
            if (i != perm2.size() - 1) {

                Integer temp = perm2.get(index);
                perm2.set(index, perm2.get(i + 1));
                perm2.set(i + 1, temp);
            }
        }

        return result;
    }

    public List<List<Integer>> permute(int[] nums) {
        if (nums.length == 1) return List.of(List.of(nums[0]));

        return permute(0, Arrays.stream(nums).boxed().toList(), new ArrayList<>(), nums);
    }
}
