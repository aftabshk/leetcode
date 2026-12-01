package org.leetcode.median_of_two_sorted_arrays;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class SolutionTest {

    @Test
    void test() {
        Assertions.assertEquals(2.0, new Solution().findMedianSortedArrays(new int[]{1, 3}, new int[]{2}));
        Assertions.assertEquals(1.0, new Solution().findMedianSortedArrays(new int[]{}, new int[]{1}));
        Assertions.assertEquals(1.0, new Solution().findMedianSortedArrays(new int[]{1}, new int[]{1}));
        Assertions.assertEquals(2.5, new Solution().findMedianSortedArrays(new int[]{1, 2}, new int[]{3, 4}));
        Assertions.assertEquals(17.0, new Solution().findMedianSortedArrays(new int[]{1, 17, 18}, new int[]{9, 16, 22, 26}));
        Assertions.assertEquals(14.5, new Solution().findMedianSortedArrays(new int[]{11, 14, 16}, new int[]{12, 15, 19}));
        Assertions.assertEquals(13.5, new Solution().findMedianSortedArrays(new int[]{11, 12, 13}, new int[]{14, 15, 16}));
        Assertions.assertEquals(19.5, new Solution().findMedianSortedArrays(new int[]{11, 12, 19}, new int[]{20, 21, 26}));
    }
}