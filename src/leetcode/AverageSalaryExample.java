package leetcode;

public class AverageSalaryExample {
    public static void main(String[] args) {
        int[] salary = {4000, 3000, 1000, 2000};
        double averageSalary = average(salary);
        System.out.println("Average Salary (excluding min and max) = " + averageSalary);
    }

    public static  double average(int [] salary){
        int min= Integer.MAX_VALUE;
        int max= Integer.MIN_VALUE;
        int sum = 0;
        for (int s : salary) {
            sum += s;
            min = Math.min(min, s);
            max = Math.max(max, s);
        }
        return (double)(sum - min - max) / (salary.length - 2);
    }
}
