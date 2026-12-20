package org.leetcode.best_time_to_buy_and_sell_stock_2;

public class Solution {

    public int maxProfit(int[] prices) {
        int lowest = Integer.MAX_VALUE;
        int profit = 0;

        for (int price : prices) {
            if (price >= lowest) {
                profit += (price - lowest);
            }
            lowest = price;
        }

        return profit;
    }
}
