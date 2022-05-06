package com.mt.demo;

import com.sun.mail.imap.Rights;
import org.junit.Test;

import java.util.Arrays;

public class MergeSort {

    @Test
    public void test(){
        //int []arr = {9,8,7,6,5,4,3,2,1};
        int []arr = {4,3,2,1};
        sort(arr);
        System.out.println(Arrays.toString(arr));
    }

    public void sort(int[] arr){
        int[] temp = new int[arr.length];
        sort(arr,0,arr.length-1,temp);
    }





    public void sort(int[] arr,int left,int right,int[] temp){
        if(left >= right){
            return;
        }
        int mid = (left+right)/2;
        sort(arr,left,mid,temp);
        sort(arr,mid+1,right,temp);
        merge(arr,left,mid,right,temp);
    }

    public void merge(int[] arr,int left,int mid,int right,int[] temp){
        int i=left;
        int j=mid+1;
        int t=0;

        while(i<=mid && j<=right){
            if(arr[i] <= arr[j]){
                temp[t++] = arr[i++];
            }else{
                temp[t++] = arr[j++];
            }
        }

        while (i<=mid){
            temp[t++] = arr[i++];
        }

        while (j<=right){
            temp[t++] = arr[j++];
        }
        int k=0;
        System.out.println("t"+t);
        while (k<t){
            arr[left+k] = temp[k++];
        }

    }
}
