package org.leetcode.randomized_set_380_medium;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.List;

class RandomizedSetTest {

    @Test
    void shouldPass() {
        RandomizedSet obj = new RandomizedSet();
        boolean firstOp = obj.remove(0);
        boolean secondOp = obj.remove(0);
        boolean insertOp = obj.insert(0);
        Integer val = obj.getRandom();
        boolean fifthOp = obj.remove(0);
        boolean sixthOp = obj.insert(0);

        Assertions.assertThat(List.of(firstOp, secondOp, insertOp, val, fifthOp, sixthOp))
                .containsExactly(false, false, true, 0, true, true);
    }
}