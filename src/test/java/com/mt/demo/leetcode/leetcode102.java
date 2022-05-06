package com.mt.demo.leetcode;

import org.junit.Test;

import javax.swing.tree.TreeNode;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class leetcode102 {
    @Test
    public void test(){

    }

    public List<List<Integer>> levelOrder(TreeNode root) {
        Queue queue = new LinkedList();
        List<List<Integer>> listList = new ArrayList<>();
        bfs(root,queue,listList);
        return  listList;
    }

    public void bfs(TreeNode root,Queue queue,List<List<Integer>> listList){
        //终止条件
        if(null == root){
            return;
        }

        queue.offer(root);
        System.out.println(" "+queue.size());
        while (!queue.isEmpty()){
            List<Integer> level = new ArrayList<Integer>();
            Integer size = queue.size();
            for (Integer integer = 0; integer < size; integer++) {
                TreeNode node = (TreeNode) queue.poll();
                level.add(node.val);
                if(null != node.left){
                    queue.offer(node.left);
                }

                if(null != node.right){
                    queue.offer(node.right);
                }
            }
            listList.add(level);


        }


    }



    private class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }
}
