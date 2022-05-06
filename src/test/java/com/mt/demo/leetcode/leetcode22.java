package com.mt.demo.leetcode;

import java.util.ArrayList;
import java.util.List;

public class leetcode22 {
    public static void main(String[] args) {
        leetcode22 leetcode22 = new leetcode22();
        List<String> list = new ArrayList<>();
        leetcode22.dfs(list,new StringBuilder(),0,0,3);
    }

    public void dfs(List<String> ans,StringBuilder cur, int left, int right, int n) {
        System.out.println("dfs->"+ "left:"+left+" right:"+right+ " cur : "+cur);
        //终止条件
        if (cur.length() == n*2) {
          //  System.out.println("add->"+cur.toString());
            ans.add(cur.toString());
            return;
        }
        //内部逻辑处理
        //循环调用
        if(left < n){
            cur.append("(");
           // System.out.println(cur);
            dfs(ans,cur,left+1,right,n);
            cur.deleteCharAt(cur.length() -1);
           // System.out.println("delete->left"+cur);
        }

        if(right < left){
            cur.append(")");
            //System.out.println(cur);
            dfs(ans,cur,left,right+1,n);

            cur.deleteCharAt(cur.length() -1);
           // System.out.println("delete->right -- "+cur);
        }
    }

    public List<String> generateParenthesis(int n) {

        List<String> ans = new ArrayList<String>();
        ge(ans,"",0,0,n);
        return ans;
    }

    public void ge(List<String> ans,String cur, int left, int right, int n) {
        System.out.println("dfs->"+ "left:"+left+" right:"+right);
        //终止条件
        if (cur.length() == n*2) {
            System.out.println("last:"+cur);
            return;
        }
        //内部逻辑处理
        //循环调用
        if(left < n){

           // System.out.println("(");
            ge(ans,cur+"(",left+1,right,n);
           // System.out.println("delete->left");
            //cur.deleteCharAt(cur.length() -1);
        }

        if(right < n){

          //  System.out.println(")");
            ge(ans,cur+")",left,right+1,n);
           // System.out.println("delete->right -- ");
            //  cur.deleteCharAt(cur.length() -1);
        }
    }
}
