package org.leetcode.maximize_sum_after_at_most_k_digit_rearrangements;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Solution {

    private int rearrange(int num) {
        return Integer.parseInt(Arrays.stream(Integer.toString(num).split(""))
                .map(Integer::valueOf)
                .sorted(Comparator.reverseOrder())
                .map(Object::toString)
                .collect(Collectors.joining()));
    }

    public long maximizeSum(int[] nums, int k) {
        long sum = 0;
        List<Integer> differences = new ArrayList<>(nums.length);

        for (int num : nums) {
            differences.add(rearrange(num) - num);
            sum += num;
        }

        List<Integer> sortedByDifferences = differences
                .stream()
                .sorted(Comparator.reverseOrder())
                /* This doesn't work because the compiler doesn't know which type is n, so can't infer and hence assumes it Object */
//                .sorted(Comparator.comparing((n) -> rearrange(n) - n).reversed())
                .toList();

        for (int i = 0; i < k; i++) {
            sum += sortedByDifferences.get(i);
        }

        return sum;
    }
}
