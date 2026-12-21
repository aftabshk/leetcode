package org.leetcode.rotting_oranges;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class SolutionTest {

    @Test
    void shouldPass1() {
        int[][] grid = new int[][]{{2, 1, 1}, {1, 1, 0}, {0, 1, 1}};

        Assertions.assertThat(new Solution().orangesRotting(grid)).isEqualTo(4);
    }

    @Test
    void shouldPass2() {
        int[][] grid = new int[][]{{2, 1, 1}, {0, 1, 1}, {1, 0, 1}};

        Assertions.assertThat(new Solution().orangesRotting(grid)).isEqualTo(-1);
    }

    @Test
    void shouldPass3() {
        int[][] grid = new int[][]{{0, 2}};

        Assertions.assertThat(new Solution().orangesRotting(grid)).isEqualTo(0);
    }
}