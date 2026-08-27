package org.leetcode.maximum_product_subarray;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class SolutionTest {

    @Test
    void shouldPass() {
        Assertions.assertEquals(6, new Solution().maxProduct(new int[]{2, 3, -2, 4}));
        Assertions.assertEquals(4, new Solution().maxProduct(new int[]{-2, -2}));
        Assertions.assertEquals(-2, new Solution().maxProduct(new int[]{-2}));
        Assertions.assertEquals(4, new Solution().maxProduct(new int[]{-2, -2, -2}));
        Assertions.assertEquals(0, new Solution().maxProduct(new int[]{-2, 0, -1}));
        Assertions.assertEquals(1, new Solution().maxProduct(new int[]{-2, 1, 0}));
        Assertions.assertEquals(60, new Solution().maxProduct(new int[]{6, 1, 5, 2}));
        Assertions.assertEquals(16, new Solution().maxProduct(new int[]{-2, -2, -2, -2}));
        Assertions.assertEquals(10, new Solution().maxProduct(new int[]{6, 0, 5, 2}));
        Assertions.assertEquals(-1, new Solution().maxProduct(new int[]{-1}));
        Assertions.assertEquals(0, new Solution().maxProduct(new int[]{0}));
        Assertions.assertEquals(0, new Solution().maxProduct(new int[]{-2, 0}));
        Assertions.assertEquals(1, new Solution().maxProduct(new int[]{-3, 1, 1}));
        Assertions.assertEquals(8, new Solution().maxProduct(new int[]{0, -3, 1, 1, 0, 2, 4}));
        Assertions.assertEquals(1, new Solution().maxProduct(new int[]{-2, 1, 0}));
        Assertions.assertEquals(0, new Solution().maxProduct(new int[]{0}));
        Assertions.assertEquals(2, new Solution().maxProduct(new int[]{2, 0}));
        Assertions.assertEquals(6, new Solution().maxProduct(new int[]{2, 3, 0}));
        Assertions.assertEquals(8, new Solution().maxProduct(new int[]{2, 3, 0, 4, 2}));
        Assertions.assertEquals(24, new Solution().maxProduct(new int[]{2, -5, -2, -4, 3}));
    }
}