package org.leetcode.matrix_set_zeroes_73_medium;

import java.util.Arrays;
import java.util.HashSet;

public class Solution {

    public void setZeroesWitAdditionalSpace(int[][] matrix) {
        HashSet<Integer> rows = new HashSet<>();
        HashSet<Integer> columns = new HashSet<>();

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] == 0) {
                    rows.add(i);
                    columns.add(j);
                }
            }
        }

        for (Integer row : rows) {
            Arrays.fill(matrix[row], 0);
        }

        for (Integer col : columns) {
            for (int i = 0; i < matrix.length; i++) {
                matrix[i][col] = 0;
            }
        }
    }

    public void setZeroes(int[][] matrix) {
        boolean zerothRow = false;
        boolean zerothColumn = false;

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] == 0) {

                    if (i == 0 && j != 0) {
                        zerothRow = true;
                        matrix[0][j] = 0;
                    }
                    else if (j == 0 && i != 0) {
                        zerothColumn = true;
                        matrix[i][0] = 0;
                    } else {
                        matrix[i][0] = 0;
                        matrix[0][j] = 0;
                    }
                }
            }
        }

        for (int i = 1; i < matrix.length; i++) {
            if (matrix[i][0] == 0) {
                Arrays.fill(matrix[i], 0);
            }
        }

        for (int column = 0; column < matrix[0].length; column++) {
            if (matrix[0][column] == 0) {
                for (int row = 0; row < matrix.length; row++) {
                    matrix[row][column] = 0;
                }
            }
        }

        if (matrix[0][0] == 0 || zerothRow) Arrays.fill(matrix[0], 0);
        if (zerothColumn) {
            for (int row = 0; row < matrix.length; row++) {
                matrix[row][0] = 0;
            }
        }
    }
}
