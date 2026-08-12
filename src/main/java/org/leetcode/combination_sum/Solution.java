package org.leetcode.combination_sum;

import java.util.ArrayList;
import java.util.List;

public class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> allCombinations = new ArrayList<>();
        for (int i = 0; i < candidates.length; i++) {
            allCombinations.addAll(combinationSum(i, candidates, target, new ArrayList<>(), 0, new ArrayList<>()));
        }
        return allCombinations;
    }

    private List<List<Integer>> combinationSum(int i, int[] candidates, int target, List<List<Integer>> allCombinations, Integer sum, List<Integer> combination) {
        sum = sum + candidates[i];
        combination.add(candidates[i]);
        if (sum > target) return allCombinations;

        if (sum == target) {
            allCombinations.add(new ArrayList<>(combination));
            return allCombinations;
        }

        for (int j = i; j < candidates.length; j++) {
            combinationSum(j, candidates, target, allCombinations, sum, combination);
            combination.remove(combination.size() - 1);
        }

        return allCombinations;
    }
}
