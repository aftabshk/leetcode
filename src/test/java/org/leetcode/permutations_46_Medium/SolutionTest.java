package org.leetcode.permutations_46_Medium;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

class SolutionTest {

    @Test
    void shouldPassWhenGiven2Elements() {
        Assertions.assertThat(new Solution().permute(new int[]{0, 1}))
                .containsExactlyInAnyOrder(List.of(0, 1), List.of(1, 0));
    }

    @Test
    void shouldPassWhenGiven3Elements() {
        Assertions.assertThat(new Solution().permute(new int[]{1, 2, 3}))
                .containsExactlyInAnyOrder(List.of(1, 2, 3),
                        List.of(1, 3, 2),
                        List.of(2, 1, 3),
                        List.of(2, 3, 1),
                        List.of(3, 1, 2),
                        List.of(3, 2, 1));
    }

    @Test
    void shouldPassWhenGiven4Elements() {
        Assertions.assertThat(new Solution().permute(new int[]{5, 4, 6, 2}))
                .containsExactlyInAnyOrder(List.of(5, 4, 6, 2),
                        List.of(5, 4, 2, 6),
                        List.of(5, 6, 4, 2),
                        List.of(5, 6, 2, 4),
                        List.of(5, 2, 4, 6),
                        List.of(5, 2, 6, 4),
                        List.of(4, 5, 6, 2),
                        List.of(4, 5, 2, 6),
                        List.of(4, 6, 5, 2),
                        List.of(4, 6, 2, 5),
                        List.of(4, 2, 5, 6),
                        List.of(4, 2, 6, 5),
                        List.of(6, 5, 4, 2),
                        List.of(6, 5, 2, 4),
                        List.of(6, 4, 5, 2),
                        List.of(6, 4, 2, 5),
                        List.of(6, 2, 5, 4),
                        List.of(6, 2, 4, 5),
                        List.of(2, 5, 4, 6),
                        List.of(2, 5, 6, 4),
                        List.of(2, 4, 5, 6),
                        List.of(2, 4, 6, 5),
                        List.of(2, 6, 5, 4),
                        List.of(2, 6, 4, 5));
    }
}