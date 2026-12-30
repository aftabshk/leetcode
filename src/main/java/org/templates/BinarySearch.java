package org.templates;

public class BinarySearch {

    public int findPeakElement(int[] nums) {
        int low = 0, high = nums.length - 1;

        while (low < high) { // Not equal to because if it reaches last element then [mid + 1] would go out of bounds.
            int mid = (low + high) / 2;

            if (nums[mid] < nums[mid + 1]) low = mid + 1;
            else high = mid; // Not (mid - 1) because if the current element is bigger
                            // than next (mid + 1) then that element is also a potential candidate
        }

        return low;
    }

    public int search(int[] nums, int target) {
        int low = 0;                    // DEFINE LOW
        int high = nums.length - 1;     // DEFINE HIGH

        while (low <= high) {           // TERMINAL CONDITION
            int mid = (low + high) / 2; // DEFINE MID

            if (nums[mid] == target) return mid;
            if (target > nums[mid]) low = mid + 1;  // INCREASE LOW
            if (target < nums[mid]) high = mid - 1; // DECREASE HIGH
        }

        return -1;
    }
}
