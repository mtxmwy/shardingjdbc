package com.mt.demo.leetcode;

import org.junit.Test;

public class leetcode148 {

    public ListNode sortList(ListNode head) {
        return sortList(head, null);
    }

    public ListNode sortList(ListNode head,ListNode tail){
        if (head == null){
            return head;
        }
        if(head.next == tail){
            head.next = null;
            return head;
        }

        ListNode fast=head,slow = head;
        while (fast != tail){
            fast = fast.next;
            slow = slow.next;
            if(fast != tail){
                fast = fast.next;
            }
        }
        ListNode mid = slow;
        ListNode list1 = sortList(head,mid);
        ListNode list2 = sortList(mid,tail);
        return merge(list1,list2);
    }

    public ListNode merge(ListNode list1,ListNode list2){
        ListNode mList = new ListNode(0);
        ListNode temp = mList;
        ListNode m1= list1;
        ListNode m2= list2;
        while (null != m1 && null != m2){
            if(m1.val <= m2.val){
                temp.next = m1;
                m1 = m1.next;
            }else{
                temp.next = m2;
                m2 = m2.next;
            }
            temp = temp.next;
        }


        if(m1 != null){
            temp.next = m1;
        }
        if(m2!=null){
            temp.next = m2;
        }

        return mList.next;
    }

    @Test
    public void test() {
        ListNode ln0 = new ListNode(4);
        ListNode ln1 = new ListNode(2);
        ListNode ln2 = new ListNode(1);
        ListNode ln3 = new ListNode(3);
        ln0.next = ln1;
        ln1.next = ln2;
        ln2.next = ln3;
        ListNode tt = sortList(ln0);
        System.out.println(tt);
    }

    @Test
    public void test2() {
        ListNode ln0 = new ListNode(4);
        for (int i = 0; i < 5; i++) {
           ln0.next = new ListNode(i);
        }
        System.out.println(ln0);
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
