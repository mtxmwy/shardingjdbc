package com.mt.demo.leetcode;

import cn.hutool.core.date.DateUtil;
import com.mt.demo.utils.DateUtils;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import static com.mt.demo.utils.DateUtils.DATE_TIME_PATTERN;

public class leetcode73 {

    public static void main(String[] args) {

        int[][] matrix = {{1,1,1},{1,0,1},{1,1,1}};
        setZeroes(matrix);
        Date date = DateUtils.stringToDate("2022-02-21 00:00:00",DATE_TIME_PATTERN);
        System.out.println((date.compareTo(new Date()) == -1));
    }

  /**
   * @Description: TODO
   * @param [matrix]       
   * @Author:      mutong
   * @CreateDate:  2022-02-21 11:55 
   * @UpdateUser:  mutong
   * @UpdateDate:  2022-02-21 11:55
   */
    public static void setZeroes(int[][] matrix) {
        int m = matrix.length,n = matrix[0].length;
        boolean[] row = new boolean[m];
        boolean[] col = new boolean[n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(matrix[i][j] == 0){
                    row[i] = col[j] = true;
                }
            }
        }

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(row[i] || col[j]){
                    matrix[i][j] = 0;
                }
            }
        }

    }
}
