package leetcode;

import java.util.Arrays;

public class MeanArrayExample {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5};
        double mean = findMean(nums);
        System.out.println("Mean = " + mean);

        System.out.println("_________________by java 8___________________");
        double meanJava8 = Arrays.stream(nums).average().orElse(0.0);
        System.out.println("Mean (Java 8) = " + meanJava8);
    }
    public static double findMean(int [] arr){
        int sum=0;
        for(int num:arr){
            sum= sum+num;
        }
        return (double) sum / arr.length;
    }
}

