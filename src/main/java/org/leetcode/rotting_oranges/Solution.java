package org.leetcode.rotting_oranges;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Solution {

    private List<List<Integer>> getNeighbours(List<Integer> cell, int m, int n) {

        return Stream.of(List.of(-1, 0), List.of(0, -1), List.of(0, 1), List.of(1, 0))
                .map(l -> List.of(l.get(0) + cell.get(0), l.get(1) + cell.get(1)))
                .filter(l -> l.get(0) >= 0 && l.get(0) < m && l.get(1) >= 0 && l.get(1) < n)
                .toList();
    }

    private Set<List<Integer>> spreadRot(List<List<Integer>> currentRotten, int[][] grid, Set<List<Integer>> alreadyTraversed) {
        Set<List<Integer>> result = new HashSet<>();

        for (List<Integer> cell : currentRotten) {
            Set<List<Integer>> neighbours = getNeighbours(cell, grid.length, grid[0].length)
                    .stream()
                    .filter(n -> grid[n.get(0)][n.get(1)] == 1)
                    .collect(Collectors.toSet());
            result.addAll(neighbours);
        }

        result.removeAll(alreadyTraversed);
        return result;
    }

    public int orangesRotting(int[][] grid) {
        int result = 0, fresh = 0;
        Set<List<Integer>> alreadyTraversed = new HashSet<>();

        List<List<Integer>> currentRotten = new ArrayList<>();

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {

                if (grid[i][j] == 2) {
                    currentRotten.add(List.of(i, j));
                } else if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }

        while (!currentRotten.isEmpty() && fresh != 0) {
            alreadyTraversed.addAll(currentRotten);
            Set<List<Integer>> nextRotten = spreadRot(currentRotten, grid, alreadyTraversed);
            fresh -= nextRotten.size();
            currentRotten.clear();
            currentRotten.addAll(nextRotten);
            result++;
        }

        if (fresh == 0) return result;
        else return -1;
    }
}
