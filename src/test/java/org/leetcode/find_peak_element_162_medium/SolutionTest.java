package org.leetcode.find_peak_element_162_medium;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class SolutionTest {

    @Test
    void shouldPass() {
        Assertions.assertThat(new Solution().findPeakElement(new int[]{20, 19, 17, 16, 21, 20}))
                .isEqualTo(0);
        Assertions.assertThat(new Solution().findPeakElement(new int[]{10, 12, 14, 16, 18, 20, 22, 19, 26, 31, 30}))
                .isEqualTo(9);
    }
}