package com.mt.demo.leetcode;

import com.alibaba.druid.sql.visitor.functions.Substring;
import org.junit.Test;
import org.junit.platform.commons.util.StringUtils;

import javax.xml.crypto.dsig.keyinfo.RetrievalMethod;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class leetcode17 {

    @Test
    public void test(){
        letterCombinations("2");
    }

    public List<String> letterCombinations(String digits) {
        Map<String,String> map = new HashMap<>();
        map.put("2","abc");
        map.put("3","def");
        map.put("4","ghi");
        map.put("5","jkl");
        map.put("6","mno");
        map.put("7","pqrs");
        map.put("8","tuv");
        map.put("9","wxyz");
        List<String> list = new ArrayList<>();
        dfs(digits,map,list,null);
        return list;
    }

    public void dfs(String digits,Map<String,String> map,List<String> list,String str){
        //终止条件
        if(StringUtils.isBlank(digits)){
            System.out.println(str);
            return;
        }
        String current = digits.substring(0,1);
        String content  = map.get(current);
        for (int i = 0; i < content.length(); i++) {
            dfs(digits.substring(1),map,list,str+content.charAt(i));
        }

    }
}
