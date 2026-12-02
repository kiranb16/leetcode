package leetcode;


import java.util.Arrays;
import java.util.Comparator;

public class SquareOfSortedArray3 {

    public static void main(String[] args) {

        int[] nums = {-4, -1, 0, 3, 10};

//        int[] result = Arrays.stream(nums)
//                .map(n -> n * n)
//                .sorted()
//                .toArray();
//
//        System.out.println(Arrays.toString(result));

        int[] result = Arrays.stream(nums)

                .peek(n -> System.out.println("Original: " + n))

                .map(n -> n * n)
                .peek(n -> System.out.println("Squared: " + n))

                .boxed()

                .sorted(Comparator.reverseOrder())
                .peek(n -> System.out.println("Sorted: " + n))

                .mapToInt(Integer::intValue)
                .toArray();
        System.out.println(Arrays.toString(result));
    }

}
