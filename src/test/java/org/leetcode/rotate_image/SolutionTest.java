package org.leetcode.rotate_image;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class SolutionTest {

    private void rotate(int[][] matrix) {
        new Solution().rotate(matrix); // adjust to your class/method
    }

    // Example 1: 3x3
    @Test
    void example1_3x3() {
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int[][] expected = {{7, 4, 1}, {8, 5, 2}, {9, 6, 3}};
        rotate(matrix);
        assertArrayEquals(expected, matrix);
    }

    // Example 2: 4x4
    @Test
    void example2_4x4() {
        int[][] matrix = {{5, 1, 9, 11}, {2, 4, 8, 10}, {13, 3, 6, 7}, {15, 14, 12, 16}};
        int[][] expected = {{15, 13, 2, 5}, {14, 3, 4, 1}, {12, 6, 8, 9}, {16, 7, 10, 11}};
        rotate(matrix);
        assertArrayEquals(expected, matrix);
    }

    // Edge: smallest input, n = 1
    @Test
    void oneByOne_unchanged() {
        int[][] matrix = {{42}};
        rotate(matrix);
        assertArrayEquals(new int[][]{{42}}, matrix);
    }

    // Edge: n = 2
    @Test
    void twoByTwo() {
        int[][] matrix = {{1, 2}, {3, 4}};
        int[][] expected = {{3, 1}, {4, 2}};
        rotate(matrix);
        assertArrayEquals(expected, matrix);
    }

    // Odd n with a center element: 5x5
    @Test
    void fiveByFive() {
        int[][] matrix = {
                { 1,  2,  3,  4,  5},
                { 6,  7,  8,  9, 10},
                {11, 12, 13, 14, 15},
                {16, 17, 18, 19, 20},
                {21, 22, 23, 24, 25}
        };
        int[][] expected = {
                {21, 16, 11,  6, 1},
                {22, 17, 12,  7, 2},
                {23, 18, 13,  8, 3},
                {24, 19, 14,  9, 4},
                {25, 20, 15, 10, 5}
        };
        rotate(matrix);
        assertArrayEquals(expected, matrix);
    }

    // Constraint boundaries: values -1000 and 1000, plus negatives and zero
    @Test
    void boundaryAndNegativeValues() {
        int[][] matrix = {
                {-1000,  0, 1000},
                {   -1, -2,   -3},
                {    5,  6,    7}
        };
        int[][] expected = {
                {   5, -1, -1000},
                {   6, -2,     0},
                {   7, -3,  1000}
        };
        rotate(matrix);
        assertArrayEquals(expected, matrix);
    }

    // Duplicate values: all equal, so the result is unchanged
    @Test
    void allSameValues() {
        int[][] matrix = {{3, 3, 3}, {3, 3, 3}, {3, 3, 3}};
        rotate(matrix);
        assertArrayEquals(new int[][]{{3, 3, 3}, {3, 3, 3}, {3, 3, 3}}, matrix);
    }

    // Four rotations return the original matrix
    @Test
    void fourRotations_returnsOriginal() {
        int[][] matrix = {{5, 1, 9, 11}, {2, 4, 8, 10}, {13, 3, 6, 7}, {15, 14, 12, 16}};
        int[][] original = deepCopy(matrix);
        for (int i = 0; i < 4; i++) rotate(matrix);
        assertArrayEquals(original, matrix);
    }

    // Max size n = 20, checked against the formula new[i][j] = old[n-1-j][i]
    @Test
    void maxSize_20x20() {
        int n = 20;
        int[][] matrix = new int[n][n];
        int v = -1000;
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                matrix[i][j] = v++;

        int[][] expected = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                expected[i][j] = matrix[n - 1 - j][i];

        rotate(matrix);
        assertArrayEquals(expected, matrix);
    }

    // In-place check: the row arrays must be the same objects after rotating
    @Test
    void rotatesInPlace_noNewRowArrays() {
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int[][] rowRefs = Arrays.copyOf(matrix, matrix.length); // copies references only
        rotate(matrix);
        for (int i = 0; i < matrix.length; i++) {
            assertSame(rowRefs[i], matrix[i], "Row " + i + " was replaced, not modified in place");
        }
    }

    private int[][] deepCopy(int[][] m) {
        int[][] copy = new int[m.length][];
        for (int i = 0; i < m.length; i++) copy[i] = m[i].clone();
        return copy;
    }

    private int[][] rotateOverDiagonal(int[][] matrix, int turns) {
        return new Solution().rotateOverDiagonal(matrix, turns); // adjust to your signature
    }

    // Test 1: 3x3, turns = 1
    @Test
    void rotate3x3_oneTurn() {
        int[][] input = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        int[][] expected = {
                {1, 4, 3},
                {8, 5, 2},
                {7, 6, 9}
        };
        assertArrayEquals(expected, rotateOverDiagonal(input, 1));
    }

    // Test 2: 5x5 (the matrix from the problem statement), turns = 1
    @Test
    void rotate5x5_oneTurn() {
        int[][] input = {
                {1, 2, 3, 4, 5},
                {6, 7, 8, 9, 10},
                {11, 12, 13, 14, 15},
                {16, 17, 18, 19, 20},
                {21, 22, 23, 24, 25}
        };
        int[][] expected = {
                {1, 16, 11, 6, 5},
                {22, 7, 12, 9, 2},
                {23, 18, 13, 8, 3},
                {24, 17, 14, 19, 4},
                {21, 20, 15, 10, 25}
        };
        assertArrayEquals(expected, rotateOverDiagonal(input, 1));
    }

    // Extra: 3x3, turns = 2 (top <-> bottom, left <-> right)
    @Test
    void rotate3x3_twoTurns() {
        int[][] input = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        int[][] expected = {
                {1, 8, 3},
                {6, 5, 4},
                {7, 2, 9}
        };
        assertArrayEquals(expected, rotateOverDiagonal(input, 2));
    }

    // Extra: 3x3, turns = 3 (same as one counter-clockwise turn)
    @Test
    void rotate3x3_threeTurns() {
        int[][] input = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        int[][] expected = {
                {1, 6, 3},
                {2, 5, 8},
                {7, 4, 9}
        };
        assertArrayEquals(expected, rotateOverDiagonal(input, 3));
    }

    // Extra: turns = 4 is a full cycle, so the matrix is unchanged
    @Test
    void rotate5x5_fourTurns_returnsOriginal() {
        int[][] input = {
                {1, 2, 3, 4, 5},
                {6, 7, 8, 9, 10},
                {11, 12, 13, 14, 15},
                {16, 17, 18, 19, 20},
                {21, 22, 23, 24, 25}
        };
        int[][] expected = {
                {1, 2, 3, 4, 5},
                {6, 7, 8, 9, 10},
                {11, 12, 13, 14, 15},
                {16, 17, 18, 19, 20},
                {21, 22, 23, 24, 25}
        };
        assertArrayEquals(expected, rotateOverDiagonal(input, 4));
    }

    // Extra: large turns should reduce modulo 4 (5 % 4 == 1)
    @Test
    void rotate3x3_largeTurns_usesModulo() {
        int[][] input = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        int[][] expected = {
                {1, 4, 3},
                {8, 5, 2},
                {7, 6, 9}
        };
        assertArrayEquals(expected, rotateOverDiagonal(input, 1_000_001)); // 1_000_001 % 4 == 1
    }

    // Extra: turns = 0 leaves the matrix unchanged
    @Test
    void rotate_zeroTurns() {
        int[][] input = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        int[][] expected = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        assertArrayEquals(expected, rotateOverDiagonal(input, 0));
    }

    // Edge: 1x1 and 2x2 have only diagonal elements, so nothing moves
    @Test
    void rotate1x1_unchanged() {
        assertArrayEquals(new int[][]{{7}}, rotateOverDiagonal(new int[][]{{7}}, 3));
    }

    @Test
    void rotate2x2_unchanged() {
        int[][] input = {{1, 2}, {3, 4}};
        int[][] expected = {{1, 2}, {3, 4}};
        assertArrayEquals(expected, rotateOverDiagonal(input, 1));
    }

    @Test
    void rotate7x7_twoTurns() {
        int[][] input = {
                { 1,  2,  3,  4,  5,  6,  7},
                { 8,  9, 10, 11, 12, 13, 14},
                {15, 16, 17, 18, 19, 20, 21},
                {22, 23, 24, 25, 26, 27, 28},
                {29, 30, 31, 32, 33, 34, 35},
                {36, 37, 38, 39, 40, 41, 42},
                {43, 44, 45, 46, 47, 48, 49}
        };
        int[][] expected = {
                { 1, 48, 47, 46, 45, 44,  7},
                {42,  9, 40, 39, 38, 13, 36},
                {35, 34, 17, 32, 19, 30, 29},
                {28, 27, 26, 25, 24, 23, 22},
                {21, 20, 31, 18, 33, 16, 15},
                {14, 37, 12, 11, 10, 41,  8},
                {43,  6,  5,  4,  3,  2, 49}
        };
        assertArrayEquals(expected, rotateOverDiagonal(input, 2));
    }
}