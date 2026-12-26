package org.leetcode.permutations_46_Medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution {

    public List<List<Integer>> permute(Integer index, List<Integer> permutation, List<List<Integer>> result, int[] nums) {
        if (index == permutation.size() - 1) { // Solution
            result.add(new ArrayList<>(permutation));
            return result;
        }

        for (int i = index; i < permutation.size(); i++) {
            permute(index + 1, new ArrayList<>(permutation), result, nums); // ATTEMPT
            if (i != permutation.size() - 1) {

                /* BACKTRACK */
                Integer temp = permutation.get(index);
                permutation.set(index, permutation.get(i + 1));
                permutation.set(i + 1, temp);
            }
        }

        return result;
    }

    public List<List<Integer>> permute(int[] nums) {
        if (nums.length == 1) return List.of(List.of(nums[0]));

        List<Integer> perm = new ArrayList<>();
        Arrays.stream(nums).boxed().forEach(perm::add);

        return permute(0, perm, new ArrayList<>(), nums);
    }
}
