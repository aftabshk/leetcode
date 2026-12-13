package org.leetcode.angle_between_hands_of_a_clock;

public class Solution {

    public double angleClock(int hour, int minutes) {
        double hourA = ((hour == 12 ? 0 : hour) * 30) + (minutes/2.0);
        double minuteA = (minutes * 6);

        double finalAngle = Math.abs(minuteA - hourA);

        return Math.min(finalAngle, Math.abs(360 - finalAngle));
    }
}
