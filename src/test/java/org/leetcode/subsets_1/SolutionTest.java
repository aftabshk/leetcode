package org.leetcode.subsets_1;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

class SolutionTest {

    @Test
    void test() {
        Assertions.assertThat(new Solution().subsets(new int[]{1, 2, 3}))
                .containsExactlyInAnyOrder(List.of(), List.of(1), List.of(2), List.of(1, 2), List.of(3), List.of(1, 3), List.of(2, 3), List.of(1, 2, 3));

        Assertions.assertThat(new Solution().subsets(new int[]{0}))
                .containsExactly(List.of(), List.of(0));

        Assertions.assertThat(new Solution().subsets(new int[]{3, 2, 4, 1}))
                .containsExactlyInAnyOrder(List.of(),
                        List.of(3),
                        List.of(2),
                        List.of(2, 3),
                        List.of(4),
                        List.of(3, 4),
                        List.of(2, 4),
                        List.of(2, 3, 4),
                        List.of(1),
                        List.of(1, 3),
                        List.of(1, 2),
                        List.of(1, 2, 3),
                        List.of(1, 4),
                        List.of(1, 3, 4),
                        List.of(1, 2, 4),
                        List.of(1, 2, 3, 4));

        Assertions.assertThat(new Solution().subsets(new int[]{9, 0, 3, 5, 7}))
                .containsExactlyInAnyOrder(List.of(),
                        List.of(9),
                        List.of(0),
                        List.of(0, 9),
                        List.of(3),
                        List.of(3, 9),
                        List.of(0, 3),
                        List.of(0, 3, 9),
                        List.of(5),
                        List.of(5, 9),
                        List.of(0, 5),
                        List.of(0, 5, 9),
                        List.of(3, 5),
                        List.of(3, 5, 9),
                        List.of(0, 3, 5),
                        List.of(0, 3, 5, 9),
                        List.of(7),
                        List.of(7, 9),
                        List.of(0, 7),
                        List.of(0, 7, 9),
                        List.of(3, 7),
                        List.of(3, 7, 9),
                        List.of(0, 3, 7),
                        List.of(0, 3, 7, 9),
                        List.of(5, 7),
                        List.of(5, 7, 9),
                        List.of(0, 5, 7),
                        List.of(0, 5, 7, 9),
                        List.of(3, 5, 7),
                        List.of(3, 5, 7, 9),
                        List.of(0, 3, 5, 7),
                        List.of(0, 3, 5, 7, 9));
    }

}