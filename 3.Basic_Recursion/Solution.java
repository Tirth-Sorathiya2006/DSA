
public class Solution {
    public static void main(String[] args) {
        System.out.println(fibbo(5));
    }

    /**
     * Prints the name "Tirth" exactly n times using recursion.
     *
     * Base Condition: Stops when n is less than or equal to 0.
     *
     * @param n number of times the name should be printed
     * Time Complexity: O(n)
     * Space Complexity: O(n) due to the recursive call stack
     */
    private static void printName(int n) {
        if(n <= 0) {
            return;
        }

        System.out.println("Tirth");
        printName(n - 1);
    }

    /**
     * Prints numbers from 1 to n in ascending order using recursion.
     *
     * The recursive call happens before printing, so numbers are
     * printed while the recursive calls return (stack unwinding).
     *
     * Base Condition: Stops when n is less than or equal to 0.
     *
     * @param n upper limit of the sequence
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    private static void print1ToN(int n) {
        if(n <= 0) {
            return;
        }

        print1ToN(n - 1);
        System.out.println(n);
    }

    /**
     * Prints numbers from n to 1 in descending order using recursion.
     *
     * The number is printed before making the recursive call.
     *
     * Base Condition: Stops when n is less than or equal to 0.
     *
     * @param n starting number of the sequence
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    private static void printNTo1(int n) {
        if(n <= 0) {
            return;
        }

        System.out.println(n);
        printNTo1(n - 1);
    }

    /**
     * Calculates the sum of all natural numbers from 1 to n
     * using recursion.
     *
     * Base Condition: Returns 0 when n is less than or equal to 0.
     *
     * Recursive Relation: sum(n) = n + sum(n - 1)
     *
     * @param n upper limit of the summation
     * @return sum of numbers from 1 to n
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    private static int sum(int n) {
        if(n <= 0) {
            return 0;
        }

        return n + sum(n - 1);
    }

    /**
     * Calculates the factorial of a non-negative integer using recursion.
     *
     * Base Condition: Returns 1 when n is 0.
     *
     * Recursive Relation: factorial(n) = n * factorial(n - 1)
     *
     * @param n number whose factorial needs to be calculated
     * @return factorial of n, or -1 if n is negative
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     *
     * Note: Long can safely store factorial values only up to 20!.
     */
    private static long factorial(int n) {
        if(n < 0) {
            return -1L;
        }

        if(n == 0) {
            return 1L;
        }

        return n * factorial(n - 1);
    }

    /**
     * Reverses an integer array in-place using recursion.
     *
     * Swaps the elements at the start and end indices, then
     * recursively moves towards the middle of the array.
     *
     * Base Condition: Stops when start >= end or when the
     * array or indices are invalid.
     *
     * @param arr array that needs to be reversed
     * @param start starting index of the array section
     * @param end ending index of the array section
     * Time Complexity: O(n)
     * Space Complexity: O(n) due to the recursive call stack
     */
    private static void reverseArray(int[] arr, int start, int end) {
        if(arr == null || arr.length == 0) {
            return;
        }

        if(start >= end || start < 0 || end < 0 ||
           end >= arr.length || start >= arr.length) {
            return;
        }

        // Swap elements at the start and end indices.
        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;

        reverseArray(arr, start + 1, end - 1);
    }

    /**
     * Checks whether a string is a palindrome using recursion.
     *
     * A palindrome reads the same forward and backward.
     * Compares characters at the start and end indices and
     * recursively moves towards the middle.
     *
     * Base Conditions:
     * 1. Returns true if the string is null (as per this method's
     *    definition).
     * 2. Returns true if the string is empty.
     * 3. Returns true when start >= end, meaning all characters
     *    have been successfully compared.
     * 4. Returns false if the indices are invalid or characters
     *    do not match.
     *
     * @param s string that needs to be checked
     * @param start starting index for comparison
     * @param end ending index for comparison
     * @return true if the string is a palindrome, otherwise false
     * Time Complexity: O(n)
     * Space Complexity: O(n) due to the recursive call stack
     */
    private static boolean isPalindrome(String s, int start, int end) {
        if(s == null || s.length() == 0) {
            return true;
        }

        if(start < 0 || end < 0 ||
           start >= s.length() || end >= s.length()) {
            return false;
        }

        if(start >= end) {
            return true;
        }

        if(s.charAt(start) != s.charAt(end)) {
            return false;
        }

        return isPalindrome(s, start + 1, end - 1);
    }

    /**
     * Calculates the nth Fibonacci number using recursion.
     *
     * Each Fibonacci number is the sum of the previous two numbers.
     *
     * Base Conditions:
     * 1. Returns -1 for negative input.
     * 2. Returns n when n is either 0 or 1.
     *
     * Recursive Relation:
     * fibbo(n) = fibbo(n - 1) + fibbo(n - 2)
     *
     * @param n position of the Fibonacci number
     * @return nth Fibonacci number, or -1 for negative input
     * Time Complexity: O(2^n) approximately
     * Space Complexity: O(n) due to the recursive call stack
     *
     * Note: Integer overflow occurs beyond Fibonacci index 46.
     */
    private static int fibbo(int n) {
        if(n < 0) {
            return -1;
        }

        if(n == 0 || n == 1) {
            return n;
        }

        return fibbo(n - 1) + fibbo(n - 2);
    }
}
