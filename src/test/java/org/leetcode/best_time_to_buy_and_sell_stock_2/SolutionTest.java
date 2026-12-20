package org.leetcode.best_time_to_buy_and_sell_stock_2;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class SolutionTest {

    @Test
    void shouldRun() {
        Assertions.assertThat(new Solution().maxProfit(new int[]{7, 1, 5, 3, 6, 4})).isEqualTo(7);
        Assertions.assertThat(new Solution().maxProfit(new int[]{1, 2, 3, 4, 5})).isEqualTo(4);
        Assertions.assertThat(new Solution().maxProfit(new int[]{7, 6, 4, 3, 1})).isEqualTo(0);
    }
}