package org.leetcode.jump_game;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class SolutionTest {

    @Test
    void shouldRun() {
        Assertions.assertThat(new Solution().canJump(new int[]{2, 3, 1, 1, 4})).isTrue();
        Assertions.assertThat(new Solution().canJump(new int[]{3, 2, 1, 0, 4})).isFalse();
        Assertions.assertThat(new Solution().canJump(new int[]{0})).isTrue();
        Assertions.assertThat(new Solution().canJump(new int[]{2, 0, 0})).isTrue();
    }
}