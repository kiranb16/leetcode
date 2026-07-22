package leetcode;

import java.util.Arrays;

public class MeanArrayexample2 {
    public static void main(String[] args) {
      int []  arr = {6,2,7,5,1,2,0,3,10,2,5,0,5,5,0,8,7,6,8,0};
      double result=trimMean(arr);
        System.out.println(result);

        System.out.println("by java 8 method");
        Arrays.sort(arr);
        int n = arr.length;
        int remove = n / 20;
       int sum= Arrays.stream(arr).skip(remove).limit(n-(2*remove)).sum();
        System.out.println("by java 8 : "+sum/(n-2*remove));
    }
    public static double trimMean(int [] arr){
        Arrays.sort(arr);
        int n=arr.length;
        int remove= n/20;
        int sum=0;
        for(int i=remove; i<n-remove; i++){
            sum=sum+arr[i];
        }
        return (double) sum / (n - 2 * remove);
    }
}

