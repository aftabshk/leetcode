package org.leetcode.jump_game_2;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class SolutionTest {


    //    @Test
    void shouldPassWithGraph() {
        Assertions.assertThat(new Solution().jumpGraph(new int[]{1, 2, 1, 1, 1})).isEqualTo(3);
        Assertions.assertThat(new Solution().jumpGraph(new int[]{4, 4, 4, 4, 4, 4, 1})).isEqualTo(2);
        Assertions.assertThat(new Solution().jumpGraph(new int[]{2, 3, 1})).isEqualTo(1);
        Assertions.assertThat(new Solution().jumpGraph(new int[]{2, 3, 0, 1, 4})).isEqualTo(2);
        Assertions.assertThat(new Solution().jumpGraph(new int[]{2, 3, 1, 1, 4})).isEqualTo(2);
        Assertions.assertThat(new Solution().jumpGraph(new int[]{0})).isEqualTo(0);
        Assertions.assertThat(new Solution().jumpGraph(new int[]{1, 2})).isEqualTo(1);
        Assertions.assertThat(new Solution().jumpGraph(new int[]{2, 1})).isEqualTo(1);
        Assertions.assertThat(new Solution().jumpGraph(new int[]{4, 6, 2, 8, 1, 2, 2, 3})).isEqualTo(2);
        Assertions.assertThat(new Solution().jumpGraph(new int[]{1, 2, 3})).isEqualTo(2);
        Assertions.assertThat(new Solution().jumpGraph(new int[]{3, 2, 1})).isEqualTo(1);
        Assertions.assertThat(new Solution().jumpGraph(new int[]{10, 9, 8, 7, 6, 5, 4, 3, 2, 1, 1, 0})).isEqualTo(2);
        Assertions.assertThat(new Solution().jumpGraph(new int[]{4, 1, 1, 3, 1, 1, 1})).isEqualTo(2);
        Assertions.assertThat(new Solution().jumpGraph(new int[]{5, 6, 4, 4, 6, 9, 4, 4, 7, 4, 4, 8, 2, 6, 8, 1, 5, 9, 6, 5, 2, 7, 9, 7, 9, 6, 9, 4, 1, 6, 8, 8, 4, 4, 2, 0, 3, 8, 5}))
                .isEqualTo(2);
    }

    @Test
    void shouldPass() {
        Assertions.assertThat(new Solution().jump(new int[]{1, 2, 1, 1, 1})).isEqualTo(3);
        Assertions.assertThat(new Solution().jump(new int[]{4, 4, 4, 4, 4, 4, 1})).isEqualTo(2);
        Assertions.assertThat(new Solution().jump(new int[]{2, 3, 1})).isEqualTo(1);
        Assertions.assertThat(new Solution().jump(new int[]{2, 3, 0, 1, 4})).isEqualTo(2);
        Assertions.assertThat(new Solution().jump(new int[]{2, 3, 1, 1, 4})).isEqualTo(2);
        Assertions.assertThat(new Solution().jump(new int[]{0})).isEqualTo(0);
        Assertions.assertThat(new Solution().jump(new int[]{1, 2})).isEqualTo(1);
        Assertions.assertThat(new Solution().jump(new int[]{2, 1})).isEqualTo(1);
        Assertions.assertThat(new Solution().jump(new int[]{4, 6, 2, 8, 1, 2, 2, 3})).isEqualTo(2);
        Assertions.assertThat(new Solution().jump(new int[]{1, 2, 3})).isEqualTo(2);
        Assertions.assertThat(new Solution().jump(new int[]{3, 2, 1})).isEqualTo(1);
        Assertions.assertThat(new Solution().jump(new int[]{10, 9, 8, 7, 6, 5, 4, 3, 2, 1, 1, 0})).isEqualTo(2);
        Assertions.assertThat(new Solution().jump(new int[]{4, 1, 1, 3, 1, 1, 1})).isEqualTo(2);
        Assertions.assertThat(new Solution().jump(new int[]{5, 6, 4, 4, 6, 9, 4, 4, 7, 4, 4, 8, 2, 6, 8, 1, 5, 9, 6, 5, 2, 7, 9, 7, 9, 6, 9, 4, 1, 6, 8, 8, 4, 4, 2, 0, 3, 8, 5}))
                .isEqualTo(5);
    }
}