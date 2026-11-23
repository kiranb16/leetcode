package leetcode;

import java.util.Arrays;

public class AverageSalaryExample2 {
    public static void main(String[] args) {
        int[] salary = {4000, 3000, 1000, 2000, 6000, 5000};
        double avg = average(salary);
        System.out.println("Average Salary (excluding min and max) = " + avg);

    }

    public static double average(int [] salary){
        Arrays.sort(salary);
        int sum=0;

        for(int i=0; i<salary.length; i++){
            sum+=salary[i];
        }
        return (double) sum / (salary.length - 2);

    }
}




