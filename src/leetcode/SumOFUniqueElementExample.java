package leetcode;

import java.util.HashMap;
import java.util.Map;

public class SumOFUniqueElementExample {


    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 2, 3};
        System.out.println(sumOFUniqueElement(arr));

    }

    public static int sumOFUniqueElement(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        int sum = 0;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 1) {
                System.out.println("Unique Element is: " + entry.getKey());
                sum = sum + entry.getKey();
            }

        }
        return sum;
    }
}