package org.leetcode.maximum_product_subarray;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

public class Solution {

    public int maxProductWithIteration(int[] nums) {
        int largestProduct = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            int nextLargestProduct = 1;
            for (int j = i; j < nums.length; j++) {
                nextLargestProduct = nextLargestProduct * nums[j];
                if (nextLargestProduct > largestProduct) largestProduct = nextLargestProduct;
            }

        }

        return largestProduct;
    }

    public int maxProduct(int[] nums) {

        return maxProduct(nums, 0);
    }

    public int maxProduct(int[] nums, Integer startIndex) {
        if (startIndex == nums.length) return 0;

        Integer allProduct = null;
        Integer largest = null;
        int indexOfFirstNegative = -1;
        Integer productTillLastOddNegative = null;
        Integer productAfterFirstNegative = null;

        for (int i = startIndex; i < nums.length; i++) {
            if (nums[i] == 0) {
                largest = Math.max(0, maxProduct(nums, i + 1));
                break;
            }
            if (indexOfFirstNegative != -1) {
                productAfterFirstNegative = productAfterFirstNegative != null ? productAfterFirstNegative * nums[i] : nums[i];
            }
            if (nums[i] < 0) {
                productTillLastOddNegative = allProduct;
                if (indexOfFirstNegative == -1) indexOfFirstNegative = i;
            }
            allProduct = allProduct != null ? allProduct * nums[i] : nums[i];
        }

        List<Integer> integers = Stream.of(allProduct, largest, productTillLastOddNegative, productAfterFirstNegative)
                .filter(Objects::nonNull)
                .toList();

        return Collections.max(integers);
    }
}
