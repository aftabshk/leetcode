package org.leetcode.mimimum_operations_to_sort_with_locked_indices;

import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;

public class MinimumOperationsToSortWithLockedIndices {

    interface Compare<T> {
        Boolean test(T n1, T n2);
    }

    public int minOperations(int[] nums, int[] locked, int k) {
        int i = 0;
        int operations = 0;
        int unlockOperations = 0;
        while (i <= nums.length - 2) {
            Function<Integer, Integer> addition = (n) -> n + 1;
            Function<Integer, Integer> substraction = (n) -> n - 1;

            Predicate<Integer> lessThan = (j) -> j <= nums.length - 2;
            Predicate<Integer> greaterThan = (j) -> j > 0;

            Compare<Integer> lesser = (n1, n2) -> n1 < n2;
            Compare<Integer> greater = (n1, n2) -> n1 > n2;

            Function<Integer, Integer> fn = null;
            Predicate<Integer> predicate = null;
            Compare<Integer> compare = null;

            if (nums[i] > nums[i + 1]) {
                fn = addition;
                predicate = lessThan;
                compare = greater;
            } else if (i > 0 && nums[i] < nums[i - 1]) {
                fn = substraction;
                predicate = greaterThan;
                compare = lesser;
            }

            if (Objects.isNull(fn)) i++;
            else {
                int j = i;
                while (predicate.test(j) && compare.test(nums[j], nums[fn.apply(j)])) {
                    Integer fnResult = fn.apply(j);
//                    System.out.printf("Computing result. Operations: %d, unlockOperations: %d, i: %d, j: %d, fnResult: %d\n", operations, unlockOperations, i, j, fnResult);
                    if ((locked[j] == 1 || locked[fnResult] == 1) && unlockOperations >= k) return -1;
                    if ((locked[j] == 1 && locked[fnResult] == 1) && unlockOperations >= k - 1) return -1;

                    if (locked[j] == 1) {
                        operations++;
                        unlockOperations++;
                        locked[j] = 0;
                    }
                    if (locked[fnResult] == 1) {
                        operations++;
                        unlockOperations++;
                        locked[fnResult] = 0;
                    }

                    operations++;
                    int temp = nums[j];
                    nums[j] = nums[fnResult];
                    nums[fnResult] = temp;

                    int loc = locked[j];
                    locked[j] = locked[fnResult];
                    locked[fnResult] = loc;

                    j = fnResult;
//                    System.out.printf("After operation, nums: %s\n", Arrays.toString(nums));
                }
            }
        }

//        System.out.println(Arrays.toString(nums));
        return operations;
    }
}
