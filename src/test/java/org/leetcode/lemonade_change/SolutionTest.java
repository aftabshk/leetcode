package org.leetcode.lemonade_change;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class SolutionTest {

    @Test
    void test() {
        Assertions.assertTrue(new Solution().lemonadeChange(new int[]{5, 5, 5, 10, 20}));
        Assertions.assertFalse(new Solution().lemonadeChange(new int[]{5, 5, 10, 10, 20}));
        Assertions.assertFalse(new Solution().lemonadeChange(new int[]{5, 5, 5, 5, 20, 20, 5, 5, 20, 5}));
        Assertions.assertFalse(new Solution().lemonadeChange(new int[]{5, 5, 20, 5, 5, 10, 5, 10, 5, 20}));
    }
}