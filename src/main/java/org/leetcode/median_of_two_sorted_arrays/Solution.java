package org.leetcode.median_of_two_sorted_arrays;

public class Solution {

//    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
//        int left = 0, right = 0;
//        int until = (nums1.length + nums2.length) / 2;
//        int[] sorted = new int[until + 1];
//        int i = 0;
//        while (i <= until) {
//            if (right >= nums2.length || (left < nums1.length && nums1[left] < nums2[right])) {
//                sorted[i] = nums1[left++];
//            }
//            else if (left >= nums1.length || nums1[left] > nums2[right]) {
//                sorted[i] = nums2[right++];
//            }
//            i++;
//        }
//
//        if ((nums1.length + nums2.length) % 2 == 1) return sorted[sorted.length - 1];
//        else return (sorted[sorted.length - 1] + sorted[sorted.length - 2]) / 2.0;
//    }

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n1 = nums1.length, n2 = nums2.length, left = (n1 + n2 + 1) / 2;
        int low = 0, high = n1;

        if (n1 > n2) return findMedianSortedArrays(nums2, nums1);

        while (low <= high) {
            int mid1 = (low + high) / 2;
            int mid2 = left - mid1;
            int l1 = Integer.MIN_VALUE, l2 = Integer.MIN_VALUE;
            int r1 = Integer.MAX_VALUE, r2 = Integer.MAX_VALUE;

            if (mid1 - 1 >= 0) l1 = nums1[mid1 - 1];
            if (mid2 - 1 >= 0) l2 = nums2[mid2 - 1];
            if (mid1 < n1) r1 = nums1[mid1];
            if (mid2 < n2) r2 = nums2[mid2];

            if (l1 <= r2 && l2 <= r1) {
                if ((n1 + n2) % 2 == 0) return (Math.max(l1, l2) + Math.min(r1, r2))/2.0;
                else return Math.max(l1, l2);
            }
            if (l1 > r2) high = mid1 - 1;
            else low = mid1 + 1;
        }

        return 0;
    }
}
