package org.leetcode.product_of_array_self_238_medium;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class SolutionTest {

    @Test
    void shouldPass() {
        Assertions.assertThat(new Solution().productExceptSelf(new int[]{1, 2, 3, 4}))
                .containsExactly(24, 12, 8, 6);
        Assertions.assertThat(new Solution().productExceptSelf(new int[]{-1, 1, 0, -3, 3}))
                .containsExactly(0, 0, 9, 0, 0);
    }

}