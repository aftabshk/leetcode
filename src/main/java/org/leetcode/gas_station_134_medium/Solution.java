package org.leetcode.gas_station_134_medium;

public class Solution {

    public int canCompleteCircuit(int[] gas, int[] cost) {

        int totalGas = 0;
        int totalCost = 0;
        for (int i = 0; i < gas.length; i++) {
            totalGas = totalGas + gas[i];
            totalCost = totalCost + cost[i];
        }

        if (totalCost > totalGas) return -1;

        totalGas = 0;
        int startIndex = 0;
        for (int i = 0; i < gas.length; i++) {
            totalGas = totalGas + gas[i];

            if (totalGas < cost[i]) {
                totalGas = 0;
                startIndex = i + 1;
            }
            else totalGas = totalGas - cost[i];
        }
        return startIndex;
    }
}
