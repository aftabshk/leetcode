package org.leetcode.mimimum_operations_to_sort_with_locked_indices;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class MinimumOperationsToSortWithLockedIndicesTest {

    @Test
    void minOperations() {
        Assertions.assertEquals(2, new MinimumOperationsToSortWithLockedIndices().minOperations(new int[]{2, 1, 3, 4}, new int[]{0, 1, 0, 1}, 1));
        Assertions.assertEquals(4, new MinimumOperationsToSortWithLockedIndices().minOperations(new int[]{3, 1, 2}, new int[]{1, 0, 1}, 2));
        Assertions.assertEquals(6, new MinimumOperationsToSortWithLockedIndices().minOperations(new int[]{34, 35, 6, 8, 92}, new int[]{0, 1, 0, 1, 1}, 2));
        Assertions.assertEquals(-1, new MinimumOperationsToSortWithLockedIndices().minOperations(new int[]{2, 1, 4, 3, 6, 5, 8, 7, 10, 9}, new int[]{1, 1, 0, 1, 0, 0, 1, 1, 1, 1}, 6));
    }
}