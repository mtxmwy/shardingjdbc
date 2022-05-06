package com.mt.demo.leetcode;

import sun.security.util.Length;

public class leetcode19 {

    public static void main(String[] args) {

        ListNode listNode = getListNode();

        int n =2;
        ListNode dummy = listNode;
        ListNode cur = listNode;
        int length = getLength(dummy);
        for (int i = 0;i<length - 2;i++){
            cur = cur.next;
        }




    }

    private static int getLength(ListNode listNode){
        int length=0;
        while (null != listNode){
            length++;
            listNode = listNode.next;
        }
        return length;
    }

    private static ListNode getListNode(){
        ListNode ln0 = new ListNode(4);
        ListNode ln1 = new ListNode(2);
        ListNode ln2 = new ListNode(1);
        ListNode ln3 = new ListNode(3);
        ln0.next = ln1;
        ln1.next = ln2;
        ln2.next = ln3;
        return ln0;
    }
}
