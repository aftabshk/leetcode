package org.leetcode.randomized_set_380_medium;

import java.util.*;

class RandomizedSet {

    private final Map<Integer, Integer> indexes;
    private final List<Integer> vals;
    private final Random random;

    public RandomizedSet() {
        this.indexes = new HashMap<>();
        this.vals = new ArrayList<>();
        this.random = new Random();
    }

    public boolean insert(int val) {
        if (this.indexes.containsKey(val)) {
            return false;
        }

        this.indexes.put(val, this.vals.size());
        this.vals.add(val);

        return true;
    }

    public boolean remove(int val) {
        if (!this.indexes.containsKey(val)) {
            return false;
        }

        Integer index = this.indexes.get(val);
        this.indexes.remove(val);

        int lastIndex = this.vals.size() - 1;
        if (index == lastIndex) {
            this.vals.remove(lastIndex);
            return true;
        }

        Integer lastValue = this.vals.get(lastIndex);

        this.vals.set(index, lastValue);
        this.vals.remove(lastIndex);

        this.indexes.put(lastValue, index);

        return true;
    }

    public int getRandom() {

        return this.vals.get(random.nextInt(this.vals.size()));
    }
}

/**
 * Your RandomizedSet object will be instantiated and called as such:
 * RandomizedSet obj = new RandomizedSet();
 * boolean param_1 = obj.insert(val);
 * boolean param_2 = obj.remove(val);
 * int param_3 = obj.getRandom();
 */
