package org.leetcode.minimize_the_max_value_of_gcd_connected_array;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SolutionTest {

    @Test
    void minimumMaxValue() {
        Assertions.assertEquals(10, new Solution().minimumMaxValue(4, 2, 8));
        Assertions.assertEquals(-1, new Solution().minimumMaxValue(2, 1, 3));
        Assertions.assertEquals(6, new Solution().minimumMaxValue(2, 0, 3));
        Assertions.assertEquals(-1, new Solution().minimumMaxValue(2, 0, 1));
        Assertions.assertEquals(842, new Solution().minimumMaxValue(283, 234, 731));
        Assertions.assertEquals(15176, new Solution().minimumMaxValue(5072, 875, 6757));
        Assertions.assertEquals(6, new Solution().minimumMaxValue(3, 0, 2));
    }

    @Test
    void longNumbers1() {
        Assertions.assertEquals(1424742, new Solution().minimumMaxValue(677234, 397167, 864609));
    }

    @Test
    void longNumbers2() {
        Assertions.assertEquals(-1, new Solution().minimumMaxValue(2748574, 1269620, 7648387));
    }

    @Test
    void longNumbers3() {
        Assertions.assertEquals(-1, new Solution().minimumMaxValue(4632802, 4407086, 6875734));
    }

    @Test
    void longNumbers4() {
        Assertions.assertEquals(-1, new Solution().minimumMaxValue(5740714, 4412177, 5508831));
    }

    @Test
    void longNumbers5() {
        Assertions.assertEquals(-1, new Solution().minimumMaxValue(24711900, 12965422, 62613073));
    }

    @Test
    void longNumbers6() {
        Assertions.assertEquals(2261859410L, new Solution().minimumMaxValue(1000000000, 0, 130929707));
    }

    @Test
    void longNumbers7() {
        Assertions.assertEquals(2621854098L, new Solution().minimumMaxValue(1000000000, 0, 310927051));
    }
}