package com.mt.demo.leetcode;

import java.util.HashMap;
import java.util.Map;

public class LRUCache {

    class DLinkList{
        int key;
        int value;
        DLinkList pre,next;
        public DLinkList(){}

        public DLinkList(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    Map<Integer,DLinkList> cache = new HashMap<>();
    DLinkList head,tail;
    int size=0;
    int capacity=0;

    public int get(int key){
        DLinkList node = cache.get(key);
        if(null == node){
            return -1;
        }
        moveToHead(node);
        return node.value;
    }

    public void put(int key,int value){
        DLinkList node = cache.get(key);
        if(null == node){
            DLinkList newNode =new DLinkList(key,value);
            cache.put(key,newNode);
            addToHead(newNode);
            ++size;
            if(size > capacity){
                removeTail();
                cache.remove(key);
                size--;
            }
        }else{
            node.value = value;
            moveToHead(node);
        }
    }

    private void moveToHead(DLinkList node) {
        node.next = head.next;
        head.next = node;
        head.next.pre = node;
        node.pre = head;
    }

    private void removeTail() {
        tail.pre = tail.pre.pre;
        tail.pre.next = tail;
    }

    private void addToHead(DLinkList newNode) {
        head.next = newNode;
        newNode.pre = head;
        newNode.next = head.next.pre;
        head.next.pre = newNode;
    }


}
