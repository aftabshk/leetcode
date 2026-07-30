package org.leetcode.fruit_into_baskets;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class SolutionTest {

    @Test
    void totalFruit() {
        Assertions.assertEquals(3, new Solution().totalFruit(new int[]{1, 2, 1}));
        Assertions.assertEquals(3, new Solution().totalFruit(new int[]{0, 1, 2, 2}));
        Assertions.assertEquals(3, new Solution().totalFruit(new int[]{0, 1, 2, 1}));
        Assertions.assertEquals(4, new Solution().totalFruit(new int[]{1, 2, 3, 2, 2}));
        Assertions.assertEquals(5, new Solution().totalFruit(new int[]{1, 2, 3, 2, 2, 4, 4, 4}));
        Assertions.assertEquals(5, new Solution().totalFruit(new int[]{3, 3, 3, 1, 2, 1, 1, 2, 3, 3, 4}));
        Assertions.assertEquals(6, new Solution().totalFruit(new int[]{0, 5, 9, 0, 9, 9, 0, 0, 2, 7}));
    }
}