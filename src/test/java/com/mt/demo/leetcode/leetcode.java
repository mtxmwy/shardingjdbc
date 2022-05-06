package com.mt.demo.leetcode;

import org.junit.Test;
import org.junit.platform.commons.util.CollectionUtils;

import java.sql.SQLOutput;
import java.util.*;


public class leetcode {

    @Test
    public void generateParenthesis() {
//        System.out.println(diguikuohao(2));

        Integer ni = 2;
        System.out.println(ni.intValue() == 2);

    }

    private String diguikuohao(int n) {

        String left[] = new String[n];
        String right[] = new String[n];
        for (int i = 0; i < n; i++) {
            left[i] = "(";
            right[i] = ")";
        }
        String result = "";
        String change="";
        for (int i = 0; i < left.length; i++) {
            for (int j = 0; j < right.length; j++) {
                if(i==j){
                    change = right[j];
                }
                if(i!=j){
                    change = left[i];
                    left[i] = right[j];
                }
            }
            result += left[i] + change;
        }
        return result;
    }

    @Test
    public void move0() {
        int[] nums = {1, 0, 0, 2, 4};
        int j = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[j] = nums[i];
                if (i != j) {
                    nums[i] = 0;
                }
                j++;
            }
        }

        System.out.println(Arrays.toString(nums));
    }

    @Test
    public void test() {
        System.out.println(longestPalindrome("cbbd"));
    }

    public String longestPalindrome(String s) {
        int start = 0, end = 0;
        for (int i = 0; i < s.length(); i++) {
            int len1 = expandAroundCenter(s, i, i);
            int len2 = expandAroundCenter(s, i, i + 1);
            int len = Math.max(len1, len2);
            if (len > end - start) {
                start = i - (len - 1) / 2;
                end = i + len / 2;
            }
        }
        return s.substring(start, end + 1);
    }

    private int expandAroundCenter(String s, int left, int right) {
        int L = left, R = right;
        while (L >= 0 && R < s.length() && s.charAt(L) == s.charAt(R)) {
            L--;
            R++;
        }
        return R - L - 1;
    }


    @Test
    public void leetcode91(){
        String s = "12121";
        int n = s.length();
        List<String> list = new ArrayList<>();
        Map<Integer,Object> map = Collections.EMPTY_MAP;
//        int[] f = new int[n+1];
//        f[0] = 1;
//        for (int i = 1; i <= n; i++) {
//            if(s.charAt(i-1) != '0'){
//                f[i] += f[i-1];
//            }
//
//            if(i>1 && s.charAt(i-2) != '0' && (s.charAt(i-2) - '0')*10 + ((s.charAt(i-1)-'0' )) <=26){
//                f[i] += f[i-2];
//            }
//
//        }
//
//        System.out.println(f[n]);

        int a = 0, b = 1, c = 0;
        for (int i = 1; i <= n; ++i) {
            c = 0;
            if (s.charAt(i - 1) != '0') {
                c += b;
            }
            if (i > 1 && s.charAt(i - 2) != '0' && ((s.charAt(i - 2) - '0') * 10 + (s.charAt(i - 1) - '0') <= 26)) {
                c += a;
            }
            a = b;
            b = c;
        }

        System.out.println(c);
    }

    @Test
    public void leetcode151(){
        System.out.println("\\s+");

    }
    @Test
    public void leetcode155(){


    }

    class MinStack{
        Deque<Integer> xStack;
        Deque<Integer> minStack;
        public MinStack(){
            xStack = new LinkedList();
            minStack = new LinkedList();
            minStack.push(Integer.MAX_VALUE);
        }

        public void push(int val){
            xStack.push(val);
            minStack.push(Math.min(minStack.peek(),val));
        }

        public void pop(){
            xStack.pop();
            minStack.pop();
        }

        public int top(){
            return xStack.peek();
        }

        public int getMin(){
            return minStack.peek();
        }

    }

    @Test
    public void leetcode160(){
        ListNode headA = new ListNode(6);
        headA.next = new ListNode(3);
        headA.next.next = new ListNode(2);

        ListNode headB = new ListNode(4);
        headB.next = new ListNode(3);
        headB.next.next = new ListNode(1);

        Set<ListNode> visited = new HashSet<>();

        ListNode temp = headA;
        while(null != temp){
            visited.add(temp);
            temp = temp.next;
        }
        temp = headB;
        while(null != temp){
            if(visited.contains(temp)){
                System.out.println("true");
            }
            temp = temp.next;
        }
        System.out.println(visited.contains(headB));


    }

    @Test
    public void leetcode19(){
        int n = 2;
        ListNode node = getListNode();
        ListNode dump = new ListNode(0,node);
        ListNode temp = dump;
//       for(int i=1;i<getLength(dump) - n;i++){
//           temp = temp.next;
//       }
      //  temp = temp.next; // 这个不会影响原链表
        temp.next = temp.next.next; //这种写法就会影响原链表
        ListNode ans = dump.next;
    }

    private int getLength(ListNode node){
        int length=0;
        while (null!= node){
            length++;
            node = node.next;
        }
        return length;
    }

    private static ListNode getListNode(){
        ListNode ln0 = new ListNode(1);
        ListNode ln1 = new ListNode(2);
        ListNode ln2 = new ListNode(3);
        ListNode ln3 = new ListNode(4);
        ln0.next = ln1;
        ln1.next = ln2;
        ln2.next = ln3;
        return ln0;
    }


    @Test
    public void leecode695(){



        for(int index =0;index!=4;index++){
            System.out.println(index);
        }
    }

    public int maxAreaOfIsland(int[][] grid) {
        int row = grid.length;
        int col = grid[0].length;
        int maxArea = 0;
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                maxArea = Math.max(maxArea,dfs(grid,i,j));
            }
        }
        return maxArea;
    }

    private int dfs(int[][] grid,int curRow,int curCol){
        if(curRow < 0 || curCol < 0 || curRow == grid.length || curCol == grid[0].length ||
                grid[curRow][curCol] != 1){
            return 0;
        }
        grid[curRow][curCol] = 0;

        int[] rowPosition = {0,0,1,-1};
        int[] colPosition = {1,-1,0,0};
        int ans = 1;
        for(int index = 0;index<4;index++){
            int next_i = curRow + rowPosition[index],next_j = curCol + colPosition[index];
            ans += dfs(grid,rowPosition[index],colPosition[index]);
        }
        return ans;
    }



    public void leetcode25(){

    }

    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode hair = new ListNode(0);
        hair.next = head;
        ListNode pre = hair;

        while(null != head){
            ListNode tail = pre;
            for(int i=0;i<k;i++){
                tail = tail.next;
                if(null == tail){
                    return hair.next;
                }
            }

            ListNode nex = tail.next;
            ListNode[] result = myReserve(head,tail);
            head = result[0];
            tail = result[1];


            pre.next = head;
            tail.next = nex;
            pre = tail;
            //下一个反转链表头部
            head = tail.next;
        }
        return hair.next;
    }

    private ListNode[] myReserve(ListNode head,ListNode tail){
        ListNode prev = tail.next;
        ListNode p = head;

        while(prev != tail){
            ListNode nex = p.next;
            p.next = prev;
            prev = p;
            p = nex;
        }
        return new ListNode[]{head,tail};

    }

}
