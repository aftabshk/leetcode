package org.leetcode.h_index_274_medium;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Solution {

    public int hIndex(int[] citations) {
        List<Integer> integers = Arrays.stream(citations).boxed().sorted(Comparator.comparingInt(n -> n)).toList();
        int hIndex = citations.length;

        for (int citation: integers) {
            if (citation >= hIndex) return hIndex;
            else --hIndex;
        }

        return hIndex;
    }
}
