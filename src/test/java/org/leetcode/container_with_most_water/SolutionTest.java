package org.leetcode.container_with_most_water;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SolutionTest {

    @Test
    void maxArea() {

        Assertions.assertEquals(49, new Solution().maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7}));
        Assertions.assertEquals(1, new Solution().maxArea(new int[]{1, 1}));
        Assertions.assertEquals(18, new Solution().maxArea(new int[]{5, 9, 6, 10}));
    }
}