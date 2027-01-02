package org.leetcode.min_ops_to_sort_permutation_3942_medium;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class SolutionTest {

    @Test
    void shouldPass() {
        Assertions.assertThat(new Solution().minOperations(new int[]{1, 2, 0}))
                .isEqualTo(2);
        Assertions.assertThat(new Solution().minOperations(new int[]{2, 0, 1, 3}))
                .isEqualTo(-1);
        Assertions.assertThat(new Solution().minOperations(new int[]{2, 1, 0, 3}))
                .isEqualTo(2);
        Assertions.assertThat(new Solution().minOperations(new int[]{1, 0, 3, 2}))
                .isEqualTo(3);
        Assertions.assertThat(new Solution().minOperations(new int[]{1, 2, 3, 4, 0}))
                .isEqualTo(3);
        Assertions.assertThat(new Solution().minOperations(new int[]{2, 3, 4, 0, 1}))
                .isEqualTo(3);
    }
}