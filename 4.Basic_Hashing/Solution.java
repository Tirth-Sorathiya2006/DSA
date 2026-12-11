import java.util.Map;
import java.util.HashMap;
import java.util.Arrays;

public class Solution {
    public static void main(String[] args) {
        int[] arr = {-8, 7, 7, 7, 1, 2, 1, 2, -7, 8, 12, 25, 70, 23, 70, 70, 70, 70, 70, -8};
        int[] ans = findLeastAndMostFrequentElements(arr);
        System.out.println(Arrays.toString(ans));
    }

    /**
    * Counts the frequency of each distinct element in the given array
    * using a HashMap and prints each element along with its frequency.
    *
    * If the array is null or empty, the method returns without printing anything.
    *
    * @param arr the input integer array
    */
    private static void countFrequency(int[] arr) {
        if(arr == null || arr.length == 0) {
            return;
        }

        Map<Integer, Integer> freq = new HashMap<>();

        // count frequncies
        for(int num : arr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        // print number : frequcies
        for(Map.Entry<Integer, Integer> pair : freq.entrySet()) {
            System.out.println(pair.getKey() + " : " + pair.getValue());
        }
    }

    /**
    * Finds the least and most frequently occurring elements in the given array.
    *
    * Uses a HashMap to calculate the frequency of each distinct element.
    * If multiple elements have the same frequency, the smaller element
    * is selected.
    *
    * Returns {-1, -1} if the input array is null or empty.
    *
    * @param arr the input integer array
    * @return an integer array containing:
    *         index 0 - the least frequent element
    *         index 1 - the most frequent element
    */
    private static int[] findLeastAndMostFrequentElements(int[] arr) {
        if(arr == null || arr.length == 0) {
            return new int[] {-1, -1};
        }
        
        Map<Integer, Integer> map = new HashMap<>();

        // count frequncies
        for(int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int minFreq = Integer.MAX_VALUE, leastFreqElement = Integer.MAX_VALUE;
        int maxFreq = Integer.MIN_VALUE, mostFreqElement = Integer.MIN_VALUE;

        // find most and least frequent elements if not found then return [-1, -1]
        for(Map.Entry<Integer, Integer> pair : map.entrySet()) {
            int num = pair.getKey();
            int freq = pair.getValue();

            if(freq > maxFreq) {
                maxFreq = freq;
                mostFreqElement = num;
            } else if(freq == maxFreq && num < mostFreqElement) {
                mostFreqElement = num;
            }

            if(freq < minFreq) {
                minFreq = freq;
                leastFreqElement = num;
            } else if(freq == minFreq && num < leastFreqElement) {
                leastFreqElement = num;
            }
        }

        return new int[] {leastFreqElement, mostFreqElement};
    }
}