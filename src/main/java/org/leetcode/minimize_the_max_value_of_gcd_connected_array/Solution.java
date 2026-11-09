package org.leetcode.minimize_the_max_value_of_gcd_connected_array;

import java.util.OptionalInt;
import java.util.stream.IntStream;

public class Solution {

    private long findPrev(long n, int lastDivisor) {
        OptionalInt first = IntStream.rangeClosed(2, lastDivisor)
                .filter((divisor) -> n % divisor == 0)
                .findFirst();
        return first.isPresent() ? n - first.getAsInt() : -1L;
    }

    private long findNext(long n, int lastDivisor) {

        for (int i = 2; i <= lastDivisor; i++) {
            if (n % i == 0) {
                return n + i;
            }
        }

        return n * 2;
    }

    private int getDivisor(int value) {

        int divisor = value;
        for (int i = 2; i <= Math.round(Math.sqrt(value)) && divisor == value; i++) {
            if (value % i == 0) {
                divisor = i;
            }
        }

        return divisor;
    }

    public long minimumMaxValue(int n, int index, int value) {
        if (value == 1) return -1;
        int lastDivisor = getDivisor(value);
        if (index != 0 && lastDivisor == value) return -1;

        long prev = value - lastDivisor;
        if (index > 0 && prev <= 0) return - 1;
        for (int i = index - 1; i > 0; i--) {
            if (prev % 2 == 0) {
                long first = prev - (2L * i);
                if (first <= 0) return -1;
                else break;
            }
            prev = findPrev(prev, lastDivisor);
            if (prev <= 0) {
                return -1;
            }
        }

        if (n - 1 == index) return value;

        long next = value + lastDivisor;

        for (int i = index + 1; i <= n - 2; i++) {
            if (next % 2 == 0) {
                next = next + (2L * (n - 1 - i));
                break;
            }
            next = findNext(next, lastDivisor);
        }

        return next;
    }
}
