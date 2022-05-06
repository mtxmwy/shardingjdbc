package com.mt.demo.leetcode;

import org.junit.Test;


public class leetcode21 {

//    public ListNode doMergeList(ListNode mergeList, ListNode l1, ListNode l2) {
//        if (null == l1 && null == l2) {
//            return mergeList;
//        }
//        ListNode subNode = new ListNode();
//        if (l1 != null && l2 == null) {
//            subNode.val = l1.val;
//            l1 = l1.next;
//
//        }
//        if (l2 != null && l1 == null) {
//            subNode.val = l2.val;
//            l2 = l2.next;
//
//        }
//        if (l1 != null && l2 != null) {
//            if (l1.val <= l2.val) {
//                subNode.val = l1.val;
//                l1 = l1.next;
//
//            } else {
//                subNode.val = l2.val;
//                l2 = l2.next;
//            }
//
//        }
//
//        ListNode next = doMergeList(mergeList, l1, l2);
//        if (null == mergeList) {
//            mergeList = subNode;
//            mergeList.next = next;
//        } else {
//            mergeList.next = subNode;
//            mergeList.next.next = next;
//        }
//        return mergeList;
//    }
//
//    public ListNode mergeTwoLists(ListNode l1, ListNode l2) {
//
//        return doMergeList(null, l1, l2);
//
//    }

    @Test
    public void test() {
        ListNode ln0 = new ListNode(1);
        ListNode ln1 = new ListNode(2);
        ListNode ln2 = new ListNode(4);
        ln0.next = ln1;
        ln1.next = ln2;


        ListNode ln10 = new ListNode(1);
        ListNode ln11 = new ListNode(3);
        ListNode ln12 = new ListNode(4);
        ln10.next = ln11;
        ln11.next = ln12;
        mergeTwoLists(ln0,ln10);
    }

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode node = new ListNode(0);
        ListNode pre = node;
        while(null != list1 && null != list2){
            if(list1.val < list2.val){
                pre.next = list1;
                list1 = list1.next;
            }else{
                pre.next = list2;
                list2 = list2.next;
            }
            pre = pre.next;
        }
        pre.next = list1 == null ? list2:list1;
        return node.next;
    }

    private class ListNode {
        ListNode next;
        int val;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

}
