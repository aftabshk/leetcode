package org.leetcode.combination_sum;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

class SolutionTest {

    @Test
    void combinationSumTest1() {
        List<List<Integer>> actual = new Solution().combinationSum(new int[]{2, 3, 6, 7}, 7);

        Assertions.assertThat(actual).containsExactlyInAnyOrder(List.of(2, 2, 3), List.of(7));
    }

    @Test
    void combinationSumTest2() {
        List<List<Integer>> actual = new Solution().combinationSum(new int[]{2, 3, 5}, 8);

        Assertions.assertThat(actual).containsExactlyInAnyOrder(List.of(2, 2, 2, 2), List.of(2, 3, 3), List.of(3, 5));
    }
}