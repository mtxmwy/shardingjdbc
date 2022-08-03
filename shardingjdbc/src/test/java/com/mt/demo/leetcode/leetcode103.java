package com.mt.demo.leetcode;

import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

public class leetcode103 {
    public static void main(String[] args) {
        int[][] matrix;

    }

    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if(null == root){
            return ans;
        }
        Deque<TreeNode> que = new LinkedList();
        que.offer(root);
        boolean isEven = true;

        while (!que.isEmpty()) {
            Deque<Integer> level = new LinkedList<>();
            int size = que.size();
            for (int i = 0; i < size; i++) {
                TreeNode curNode = que.pop();
                if (isEven) {
                    level.offerFirst(curNode.val);
                }else{
                    level.offerLast(curNode.val);
                }

                if (curNode.left != null){
                    que.offer(curNode.left);
                }
                if(curNode.right != null){
                    que.offer(curNode.right);
                }
            }
            ans.add(new LinkedList<Integer>(level));
            isEven = !isEven;


        }
        return ans;
    }
}
