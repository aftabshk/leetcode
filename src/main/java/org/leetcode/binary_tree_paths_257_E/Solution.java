package org.leetcode.binary_tree_paths_257_E;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Solution {


    //     Definition for a binary tree node.
    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    private List<String> binaryTreePaths(List<TreeNode> paths, TreeNode node, List<String> result) {

        if (node.left == null && node.right == null) { // SOLUTION
            result.add(paths.stream().map(p -> "" + p.val).collect(Collectors.joining("->")));
        }

        for (TreeNode childNode : new TreeNode[]{node.left, node.right}) {

            if (childNode == null) continue;

            paths.add(childNode); // CHOOSE FOR ATTEMPT
            binaryTreePaths(paths, childNode, result); // ATTEMPT
            paths.remove(paths.size() - 1); // BACKTRACK
        }

        return result;
    }

    public List<String> binaryTreePaths(TreeNode root) {
        List<TreeNode> path = new ArrayList<>();
        path.add(root);

        return binaryTreePaths(path, root, new ArrayList<>());
    }
}
