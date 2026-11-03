package org.leetcode.valid_paranthesis;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SolutionTest {

    @Test
    void isValid() {

        Assertions.assertTrue(new Solution().isValid("()"));
        Assertions.assertFalse(new Solution().isValid("({)"));
        Assertions.assertTrue(new Solution().isValid("({})"));
        Assertions.assertFalse(new Solution().isValid("({[][})"));
        Assertions.assertFalse(new Solution().isValid("({["));
        Assertions.assertFalse(new Solution().isValid("]()"));
    }
}