package org.leetcode.subsets_1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Solution {

    private List<List<Integer>> findNextAfter(int startOfNextElement, List<Integer> set, int[] nums) {
        int i = startOfNextElement;
        List<List<Integer>> nextSubsets = new ArrayList<>();

        while (i < nums.length) {
            List<Integer> subset = new ArrayList<>(set);
            subset.add(nums[i++]);
            subset.sort(Comparator.comparingInt(n -> n));
            nextSubsets.add(subset);
        }

        return nextSubsets;
    }

    private void nextSubsets(List<List<Integer>> all, int startOfNextElement, List<List<Integer>> added, int[] nums) {

        List<List<Integer>> nextSubsets = new ArrayList<>();

        while (!added.isEmpty()) {
            List<Integer> first = added.get(0);
            added.remove(0);
            nextSubsets.addAll(findNextAfter(startOfNextElement++, first, nums));
            if (!nextSubsets.isEmpty()) {
                all.addAll(nextSubsets);
                nextSubsets(all, startOfNextElement, nextSubsets, nums);
            } else {
                return;
            }
        }
    }

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> allSubsets = new ArrayList<>();
        allSubsets.add(List.of());

        for (int i = 0; i < nums.length; i++) {
            List<List<Integer>> added = new ArrayList<>();
            added.add(List.of(nums[i]));
            allSubsets.addAll(added);
            nextSubsets(allSubsets, i + added.get(0).size(), new ArrayList<>(added), nums);
        }

        return allSubsets;
    }
}
