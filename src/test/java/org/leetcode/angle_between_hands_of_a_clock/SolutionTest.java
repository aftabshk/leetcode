package org.leetcode.angle_between_hands_of_a_clock;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class SolutionTest {

    @Test
    void shouldRun() {
        Assertions.assertThat(new Solution().angleClock(12, 30)).isEqualTo(165.);
        Assertions.assertThat(new Solution().angleClock(1, 30)).isEqualTo(135.);
        Assertions.assertThat(new Solution().angleClock(1, 0)).isEqualTo(30.);
        Assertions.assertThat(new Solution().angleClock(3, 30)).isEqualTo(75.);
        Assertions.assertThat(new Solution().angleClock(3, 15)).isEqualTo(7.5);
        Assertions.assertThat(new Solution().angleClock(8, 7)).isEqualTo(158.5);
    }
}