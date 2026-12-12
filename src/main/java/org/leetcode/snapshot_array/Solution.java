package org.leetcode.snapshot_array;

import java.util.*;

class Solution {

    private final int[] array;

    private final Map<Integer, List<Operation>> snapshotOps;

    private int currentSnapId;

    private final class Operation {
        Integer operationId;
        int index;
        int val;

        public Operation(Integer operationId, int index, int val) {
            this.operationId = operationId;
            this.index = index;
            this.val = val;
        }

        @Override
        public String toString() {
            return "Operation{" +
                    "operationId=" + operationId +
                    ", index=" + index +
                    ", val=" + val +
                    '}';
        }
    }

    public Solution(int length) {
        array = new int[length];
        currentSnapId = 0;
        snapshotOps = new HashMap<>();
        snapshotOps.put(currentSnapId, new ArrayList<>());
    }

    public void set(int index, int val) {
        array[index] = val;
        List<Operation> operations = snapshotOps.get(currentSnapId);
        addNewOp(operations, new Operation(1, index, val));
    }

    private void addNewOp(List<Operation> operations, Operation operation) {
        int low = 0;
        int high = operations.size() - 1;

        if (operations.isEmpty()) {
            operations.add(0, operation);
            return;
        }

        int index = -1;

        while (low <= high && index == -1) {
            int mid = (low + high) / 2;
            Operation operation1 = operations.get(mid);

            if (operation1.index == operation.index) index = mid;
            else if (operation1.index < operation.index) low = mid + 1;
            else high = mid - 1;
        }

        if (index == -1) {
            operations.add(low, operation);
            return;
        }

        boolean lastIndex = false;
        while (!lastIndex && index < (operations.size() - 1)) {
            if (operations.get(index).index != operations.get(index + 1).index) lastIndex = true;
            else index++;
        }

        index++;
        operations.add(index, operation);
    }

    public int snap() {
        int result = currentSnapId++;
        snapshotOps.put(currentSnapId, new ArrayList<>());
        return result;
    }

    public int get(int index, int snapId) {

        for (int i = snapId; i >= 0; i--) {
            List<Operation> operations = snapshotOps.get(i);
            Integer lastIndex = findLastOp(operations, index);

            if (lastIndex != null) return operations.get(lastIndex).val;
        }

        return 0;
    }

    private Integer findLastOp(List<Operation> operations, int index) {
        int low = 0;
        int high = operations.size() - 1;

        if (operations.isEmpty()) return null;

        int foundIndex = -1;

        while (low <= high && foundIndex == -1) {
            int mid = (low + high) / 2;
            Operation operation1 = operations.get(mid);

            if (operation1.index == index) foundIndex = mid;
            else if (operation1.index < index) low = mid + 1;
            else high = mid - 1;
        }
        System.out.println("Found Index " + foundIndex);

        if (foundIndex == -1) return null;

        boolean lastIndex = false;
        while (!lastIndex && foundIndex < (operations.size() - 1)) {
            if (operations.get(foundIndex).index != operations.get(foundIndex + 1).index) lastIndex = true;
            else foundIndex++;
        }

        return foundIndex;
    }

    public static void main(String[] args) {

        Solution obj = new Solution(3);
        System.out.println("created");
        obj.snap();
        System.out.println("snap complete");
        System.out.println("get complete " + obj.get(1, 0));
        System.out.println("get complete " + obj.get(0, 0));
        obj.snap();
        System.out.println("snap complete");
        System.out.println("get complete " + obj.get(1, 0));
        obj.snap();
        System.out.println("snap complete");
        obj.set(2, 12);
        System.out.println("set complete");
        obj.set(1, 18);
        System.out.println("set complete");
        System.out.println("get complete " + obj.get(0, 0));
        obj.snap();
        System.out.println("snap complete");
        System.out.println("get complete " + obj.get(1, 3));
        obj.set(0, 14);
        System.out.println("set complete");
        obj.snap();
        System.out.println("snap complete");
        obj.snap();
        System.out.println("snap complete");
        System.out.println("get complete " + obj.get(0, 1));
        obj.set(0, 10);
        System.out.println("set complete");

        System.out.println(Arrays.toString(obj.array));
        System.out.println(obj.snapshotOps);
    }
}
