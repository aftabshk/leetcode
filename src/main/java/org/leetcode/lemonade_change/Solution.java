package org.leetcode.lemonade_change;

public class Solution {

    /** This solution considers all the denominations that are there in the array so it could future ones as well */

//    public boolean lemonadeChange(int[] bills) {
//        Map<Integer, Integer> register = new HashMap<>();
//        List<Integer> debt = new ArrayList<>(bills.length);
//
//        for (int bill : bills) {
//            register.putIfAbsent(bill, 0);
//            register.computeIfPresent(bill, (k, v) -> v + 1);
//
//            int rem = bill - 5;
//            if (rem > 0) debt.add(rem);
//        }
//
//        int[] registerBills = new int[]{20, 10, 5};
//        int[] registerValues = new int[]{register.getOrDefault(20, 0),
//                register.getOrDefault(10, 0),
//                register.getOrDefault(5, 0)};
//
//
//        for (Integer rem : debt) {
//            int amt = rem;
//
//            for (int i = 0; i < registerBills.length; i++) {
//                if (amt/registerBills[i] > 0) {
//                    int requiredBills = amt / registerBills[i];
//
//                    amt = amt - (registerBills[i] * Math.min(requiredBills, registerValues[i]));
//
//                    if (registerValues[i] > requiredBills)
//                        registerValues[i] = registerValues[i] - requiredBills;
//                    else
//                        registerValues[i] = 0;
//                }
//            }
//
//            if (amt != 0) return false;
//        }
//
//        return true;
//    }

//    public boolean lemonadeChange(int[] bills) {
//
//        int[] denomoniations = new int[]{20, 10, 5};
//        int[] values = new int[]{0, 0, 0};
//
//        for (int bill : bills) {
//
//            int rem = bill - 5;
//            if (rem > 0) {
//
//                for (int i = 0; i < denomoniations.length; i++) {
//
//                    int denomoniation = denomoniations[i];
//                    int val = values[i];
//
//                    values[i] = Math.max(val - rem / denomoniation, 0);
//                    rem = rem - (denomoniation * Math.min(val, rem / denomoniation));
//                }
//
//                if (rem != 0) return false;
//
//            }
//            if (bill == 10) values[1]++;
//            if (bill == 5) values[2]++;
//
//        }
//        return true;
//    }

    public boolean lemonadeChange(int[] bills) {

        int fiveBills = 0;
        int tenBills = 0;

        for (int bill : bills) {

            if (bill == 5) fiveBills++;

            if (bill == 10) {
                if (fiveBills == 0) return false;
                fiveBills--;
                tenBills++;
            }

            if (bill == 20) {
                if (fiveBills > 0 && tenBills > 0) {
                    fiveBills--;
                    tenBills--;
                } else if (fiveBills > 2) {
                    fiveBills -= 3;
                } else {
                    return false;
                }
            }
        }

        return true;
    }

}
