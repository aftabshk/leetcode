package org.leetcode.h_index_274_medium;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Solution {

    public int hIndexWithQuickSort(int[] citations) {
        List<Integer> integers = Arrays.stream(citations).boxed().sorted(Comparator.comparingInt(n -> n)).toList();
        int hIndex = citations.length;

        for (int citation: integers) {
            if (citation >= hIndex) return hIndex;
            else --hIndex;
        }

        return hIndex;
    }

    public int hIndex(int[] citations) {
        int[] sorted = new int[citations.length + 1];

        for (int citation: citations) {
            sorted[Math.min(citations.length, citation)]++;
        }

        int hIndex = 0;

        for (int i = sorted.length - 1; i > 0; i--) {

            if (hIndex + sorted[i] >= i) return i;
            else {
                hIndex = hIndex + sorted[i];
            }
        }
        return 0;
    }
}
