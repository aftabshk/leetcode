package org.leetcode.maximize_sum_after_at_most_k_digit_rearrangements;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

class SolutionTest {

    @Test
    void maximizeSum() {
        Assertions.assertEquals(274, new Solution().maximizeSum(new int[]{26, 6, 37, 41, 27, 29}, 2));
        Assertions.assertEquals(248, new Solution().maximizeSum(new int[]{32, 16, 12, 14, 39, 36}, 2));
        Assertions.assertEquals(123, new Solution().maximizeSum(new int[]{16, 11, 15, 18}, 1));
        Assertions.assertEquals(366, new Solution().maximizeSum(new int[]{123, 45}, 1));
        Assertions.assertEquals(341, new Solution().maximizeSum(new int[]{102, 90, 14}, 2));
        Assertions.assertEquals(195, new Solution().maximizeSum(new int[]{14, 3, 6, 19, 18}, 2));
        Assertions.assertEquals(119, new Solution().maximizeSum(new int[]{11, 26, 11, 25, 10}, 1));
        Assertions.assertEquals(1550, new Solution().maximizeSum(new int[]{76, 48, 55, 118, 23, 97, 58, 99, 123, 92, 68}, 1));
    }

    @Test
    void largeInput() {
        int[] nums;

        try (FileInputStream fs = new FileInputStream("/Users/aftab.shaikh/personal/leetcode/src/test/resources/maximize_sum_after_at_most_k_digit_rearrangements.txt")) {
            List<Integer> list = Arrays.stream(new String(fs.readAllBytes()).split(",")).map(Integer::valueOf).toList();
            nums = new int[list.size()];

            for (int i = 0; i < list.size(); i++) {
                nums[i] = list.get(i);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        Assertions.assertEquals(64006848212840L, new Solution().maximizeSum(nums, 63237));
    }
}