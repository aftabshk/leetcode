package org.leetcode.rotate_image;

public class Solution {

    public void rotate(int[][] matrix) {
        int[][] result = new int[matrix.length][matrix[0].length];
        int highestIndex = matrix.length - 1;

        for (int x = 0; x < matrix.length; x++) {
            for (int y = 0; y < matrix[0].length; y++) {
                int x1 = y;
                int y1 = highestIndex - x;

                result[x1][y1] = matrix[x][y];
            }
        }

        for (int x = 0; x < matrix.length; x++) {
            System.arraycopy(result[x], 0, matrix[x], 0, matrix[0].length);
        }
    }

    public int[][] rotateOverDiagonal(int[][] matrix, int turns) {
        int[][] result = new int[matrix.length][matrix[0].length];
        int highestIndex = matrix.length - 1;

        int remainingTurns = turns % 4;
        for (int x = 0; x < matrix.length; x++) {
            for (int y = 0; y < matrix[0].length; y++) {
                int x1 = x;
                int y1 = y;
                if (!liesOnDiagonal(x, y, highestIndex)) {

                    if (remainingTurns == 1) {
                        x1 = y;
                        y1 = highestIndex - x;
                    }
                    if (remainingTurns == 2) {
                        x1 = highestIndex - x;
                        y1 = highestIndex - y;
                    }
                    if (remainingTurns == 3) {
                        x1 = highestIndex - y;
                        y1 = x;
                    }
                }

                result[x1][y1] = matrix[x][y];
            }
        }

        return result;
    }

    private boolean liesOnDiagonal(int x, int y, int highestIndex) {
        return x == y || x + y == highestIndex;
    }
}
