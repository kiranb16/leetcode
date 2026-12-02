package leetcode;

import java.util.Arrays;

public class SquareOfSortedArray2 {

    public static void main(String[] args) {
        int [] nums={-4,-1,0, 3,10};
        int [] sorted =sortedArraysSquares(nums);
        System.out.println("sorted array :"+Arrays.toString(sorted));
    }

    private static int[] sortedArraysSquares(int[] nums) {

        int n= nums.length;
        int [] result= new int[n];

        for(int i=0; i<n; i++){
            result[i]= nums[i]* nums[i];
        }
        Arrays.sort(result);
        return result;
    }
}


