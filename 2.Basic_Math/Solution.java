
public class Solution {

    public static void main(String[] args) {
        int num = 5441;

        System.out.println(countDigits(num));
        System.out.println(reverseNumber(num));
    }

    /**
     * Counts the total number of digits in a given integer.
     *
     * Approach:
     * 1. Handle zero separately because log10(0) is undefined.
     * 2. Convert the number to its positive equivalent using long
     *    to safely handle Integer.MIN_VALUE.
     * 3. Use log10(n) to determine the number of digits.
     * 4. Add 1 because log10(1000) = 3, but 1000 has 4 digits.
     *
     * Time Complexity: O(1)
     * Space Complexity: O(1)
     */
    private static int countDigits(int num) {
        if(num == 0) {
            return 1;
        }

        long n = Math.abs((long) num);
        return (int) Math.log10(n) + 1;
    }

    /**
     * Reverses the digits of a given integer.
     *
     * Approach:
     * 1. Store the absolute value of the number in a long variable.
     * 2. Extract the last digit using modulo (%) 10.
     * 3. Append the extracted digit to the reversed number.
     * 4. Remove the last digit using division (/) by 10.
     * 5. Restore the original sign if the input was negative.
     *
     * Example:
     * Input: 1234
     * Output: 4321
     *
     * Input: -123
     * Output: -321
     *
     * Time Complexity: O(log10(n))
     * Space Complexity: O(1)
     */
    private static long reverseNumber(int num) {
        long n = Math.abs((long) num);
        long rev = 0L;

        while(n > 0) {
            rev = (rev * 10) + (n % 10);
            n /= 10;
        }

        return (num < 0) ? -rev : rev;
    }

    /**
     * Checks whether a given number is a palindrome.
     *
     * A palindrome number reads the same forward and backward.
     *
     * Approach:
     * 1. Negative numbers cannot be palindromes.
     * 2. Reverse the given number using reverseNumber().
     * 3. Compare the reversed number with the original number.
     *
     * Examples:
     * 121 -> true
     * 123 -> false
     * 0   -> true
     * -121 -> false
     *
     * Time Complexity: O(log10(n))
     * Space Complexity: O(1)
     */
    private static boolean isPalindrome(int num) {
        if(num < 0) {
            return false;
        }

        return num == reverseNumber(num);
    }

    /**
     * Checks whether a given number is an Armstrong number.
     *
     * An Armstrong number is a number whose sum of digits,
     * each raised to the power of the total number of digits,
     * equals the original number.
     *
     * Example:
     * 153 = 1^3 + 5^3 + 3^3
     *     = 1 + 125 + 27
     *     = 153
     *
     * Approach:
     * 1. Zero is an Armstrong number.
     * 2. Negative numbers are not Armstrong numbers.
     * 3. Calculate the total number of digits.
     * 4. Extract each digit using modulo (%) 10.
     * 5. Raise each digit to the total number of digits.
     * 6. Add the results to sum.
     * 7. Compare sum with the original number.
     *
     * Time Complexity: O(log10(n))
     * Space Complexity: O(1)
     */
    private static boolean isArmstrongNumber(int num) {
        if(num == 0) {
            return true;
        }

        if(num < 0) {
            return false;
        }

        int n = num;
        long sum = 0L;
        int totalDigits = countDigits(num);

        while(n > 0) {
            sum += (long) Math.pow(n % 10, totalDigits);
            n /= 10;
        }

        return sum == num;
    }

    /**
     * Prints all divisors of a given positive integer.
     *
     * The isAsc parameter controls the traversal approach:
     *
     * true:
     * Prints divisors in ascending order.
     *
     * false:
     * Prints divisors using square-root traversal.
     * The output is not necessarily sorted.
     *
     * Approach when isAsc is true:
     * 1. Iterate from 1 to num / 2.
     * 2. Check whether num is divisible by i.
     * 3. Print i whenever it is a divisor.
     * 4. Print num itself at the end.
     *
     * Approach when isAsc is false:
     * 1. Iterate from 1 to sqrt(num).
     * 2. If i divides num, print i.
     * 3. Also print num / i if it is different from i.
     * 4. Avoid printing duplicate divisors for perfect squares.
     *
     * Time Complexity:
     * isAsc = true  -> O(n)
     * isAsc = false -> O(sqrt(n))
     *
     * Space Complexity: O(1)
     */
    private static void printAllDevisors(int num, boolean isAsc) {
        if(num <= 0) {
            return;
        }

        if(isAsc) {

            for(int i = 1; i <= (num / 2); i++) {
                if(num % i == 0) {
                    System.out.print(i + " ");
                }
            }

            System.out.print(num);

        } else {

            for(int i = 1; i <= num / i; i++) {

                if(num % i == 0) {
                    System.out.print(i + " ");

                    if(num / i != i) {
                        System.out.print((num / i) + " ");
                    }
                }
            }
        }
    }

    /**
     * Checks whether a given number is prime.
     *
     * A prime number is a number greater than 1
     * that has exactly two factors: 1 and itself.
     *
     * Approach:
     * 1. Numbers less than or equal to 1 are not prime.
     * 2. Check divisibility starting from 2.
     * 3. Only check up to the square root of num.
     * 4. If any divisor is found, return false.
     * 5. If no divisor is found, return true.
     *
     * Examples:
     * 2  -> true
     * 7  -> true
     * 12 -> false
     * 1  -> false
     *
     * Time Complexity: O(sqrt(n))
     * Space Complexity: O(1)
     */
    private static boolean isPrime(int num) {
        if(num <= 1) {
            return false;
        }

        for(int i = 2; i <= num / i; i++) {
            if(num % i == 0) {
                return false;
            }
        }

        return true;
    }

    /**
     * Calculates the GCD (Greatest Common Divisor),
     * also known as HCF (Highest Common Factor).
     *
     * Approach:
     * 1. Reject negative inputs and the undefined (0, 0) case
     *    according to this implementation's convention.
     * 2. Assign the larger number to a and the smaller to b.
     * 3. Apply the Euclidean algorithm.
     * 4. Calculate the remainder of a divided by b.
     * 5. Replace a with b and b with the remainder.
     * 6. Continue until b becomes zero.
     * 7. The remaining value of a is the GCD.
     *
     * Example:
     * gcd(12, 18)
     *
     * 18 % 12 = 6
     * 12 % 6  = 0
     *
     * GCD = 6
     *
     * Time Complexity: O(log(min(a, b)))
     * Space Complexity: O(1)
     */
    private static int gcd(int num1, int num2) {
        if(num1 < 0 || num2 < 0 || (num1 == 0 && num2 == 0)) {
            return 0;
        }

        int a = num1 > num2 ? num1 : num2;
        int b = num1 > num2 ? num2 : num1;

        while(b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }

        return a;
    }

    /**
     * Calculates the LCM (Least Common Multiple)
     * of two integers.
     *
     * Formula:
     *
     * LCM(a, b) = (a * b) / GCD(a, b)
     *
     * Approach:
     * 1. If either number is zero, LCM is zero.
     * 2. Calculate the GCD using the gcd() method.
     * 3. If GCD is zero, return zero according to this
     *    implementation's input convention.
     * 4. Divide one number by GCD before multiplying.
     * 5. Use long to prevent int multiplication overflow.
     *
     * Example:
     * LCM(12, 18)
     *
     * GCD = 6
     * LCM = (12 * 18) / 6
     *     = 36
     *
     * Time Complexity: O(log(min(a, b)))
     * Space Complexity: O(1)
     *
     * Note:
     * This implementation accepts non-negative inputs.
     */
    private static long lcm(int num1, int num2) {
        if(num1 == 0 || num2 == 0) {
            return 0;
        }

        int gcd = gcd(num1, num2);

        if(gcd == 0) {
            return 0;
        }

        return (1L * num1 * num2) / gcd;
    }
}
