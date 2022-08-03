package com.mt.demo.leetcode;

import com.mt.demo.model.outBomOrder;
import org.junit.Test;

public class leetcode2 {
    
    @Test
    public void test(){

        ListNode ln0 = new ListNode(4);
        ListNode ln1 = new ListNode(2);
        ListNode ln2 = new ListNode(1);
        ListNode ln3 = new ListNode(3);
        ln0.next = ln1;
        ln1.next = ln2;
        ln2.next = ln3;

        ListNode l1;ListNode l2;
        l1 = ln0;
        l2 = ln1;


        int carry = 0;
        ListNode head = null;
        ListNode tail = null;
        while (null != l1 || null != l2){
            int n1 = l1 == null? 0:l1.val;
            int n2 = l2 == null? 0:l2.val;
            int sum = n1 + n2 +carry;
            carry  = sum / 10;
            if(null == head){
                head = tail = new ListNode(sum%10);
            }else{
                tail.next = new ListNode(sum%10);
                tail = tail.next;
            }

            if(null != l1){
                l1= l1.next;
            }

            if(null != l2){
                l2 = l2.next;
            }
            if(carry > 0){
                tail.next = new ListNode(carry);
            }
        }



    }


    @Test
    public void use(){
        outBomOrder out = new outBomOrder();

        out.setId("1");
        outBomOrder out1=null,out2=null;
        out1 = out2 = out;
        out2.setId("2");
        System.out.println(out);
        System.out.println(out1);
        System.out.println(out2);
    }


}
