package leetcode;

import java.util.Arrays;

public class MinimumPlatform {
    public static void main(String[] args) {
        int[] arrival = {900, 940, 950, 1100, 1500, 1800};
        int[] departure = {910, 1200, 1120, 1130, 1900, 2000};
        System.out.println("Minimum Platforms Required = " + findPlatform(arrival, departure));
    }

    public static int findPlatform(int[] arrival, int[] departure) {
        Arrays.sort(arrival);
        Arrays.sort(departure);
        int platformsNeeded = 1;
        int maxPlatforms = 1;
        int i = 1; // arrival pointer
        int j = 0; // departure pointer
        while (i < arrival.length && j < departure.length) {
            if (arrival[i] <= departure[j]) {
                platformsNeeded++;
                i++;
            } else {
                platformsNeeded--;
                j++;
            }
            maxPlatforms = Math.max(maxPlatforms, platformsNeeded);
        }
        return maxPlatforms;
    }
}

