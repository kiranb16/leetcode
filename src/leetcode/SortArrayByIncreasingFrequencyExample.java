package leetcode;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SortArrayByIncreasingFrequencyExample {
    public static void main(String[] args) {
        int[] nums = {2, 3, 1, 3, 2};

        int[] result = frequencySort(nums);

        System.out.println(Arrays.toString(result));
    }

    public static int[] frequencySort(int[] nums) {
        Map<Integer, Long> freqMap = Arrays.stream(nums).boxed().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        return Arrays.stream(nums).boxed().sorted((a, b) -> {
                    long freqA = freqMap.get(a);
                    long freqB = freqMap.get(b);

                    System.out.println("----------------");
                    System.out.println("Comparing " + a + " and " + b);
                    System.out.println("Frequency of " + a + " = " + freqA);
                    System.out.println("Frequency of " + b + " = " + freqB);

                    if (freqA == freqB) {
                        return b - a; // Descending value
                    }
                    return Long.compare(freqA, freqB); // Ascending frequency
                }).mapToInt(Integer::intValue)
                .toArray();
    }
}

