package leetcode;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.*;

public class SumOFUniqueElementExample2 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 2, 3};
        int sum = sumOfUniqueElements(arr);
        System.out.println("Sum of Unique Elements: " + sum);
    }

    public static  int sumOfUniqueElements(int[] nums){
   Map<Integer, Long> freqMap =Arrays.stream(nums).boxed().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

        freqMap.entrySet().stream().filter(e->e.getValue()==1).forEach(e-> System.out.println("Unique Element is: "+e.getKey()));
        return  freqMap.entrySet().stream().filter(e->e.getValue()==1).mapToInt(Map.Entry::getKey).sum();

    }
}
