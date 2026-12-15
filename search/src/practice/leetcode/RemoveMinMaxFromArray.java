package practice.leetcode;

import java.util.Scanner;

/**
 * There is an element in nums that has the lowest value and an element that has the highest value.
 * We call them the minimum and maximum respectively. Your goal is to remove both these elements from the array.
 * <p>
 * A deletion is defined as either removing an element from the front of the array or removing an element from the back of the array.
 * <p>
 * Return the minimum number of deletions it would take to remove both the minimum and maximum element from the array.
 * <p>
 * Constraints:
 * 1 <= nums.length <= 105
 * -105 <= nums[i] <= 105
 * The integers in nums are distinct.
 * <p>
 * Input sample
 * [2, 10, 7, 5, 4, 1, 8, 6]
 * Output sample
 * 5
 */
public class RemoveMinMaxFromArray {

    public static void read() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        int ans = minimumDeletions(numbers);
        System.out.println(ans);
    }

    public static int minimumDeletions(int[] numbers) {
        if (numbers.length == 1) {
            return 1;
        }
        if (numbers.length == 2) {
            return 2;
        }

        int min = Integer.MAX_VALUE;
        int minPosition = 0;
        int max = Integer.MIN_VALUE;
        int maxPosition = 0;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] < min) {
                min = numbers[i];
                minPosition = i;
            }
            if (numbers[i] > max) {
                max = numbers[i];
                maxPosition = i;
            }
        }
        int left = maxPosition > minPosition ? minPosition : maxPosition;
        int right = maxPosition > minPosition ? maxPosition : minPosition;
        int dist1 = left + 1;
        int dist2 = right - left + 1;
        int dist3 = numbers.length - right;

        int headMiddle = dist1 + dist2 - 1;
        int middleTail = dist2 + dist3 - 1;
        int headTail = dist1 + dist3;

        if (headMiddle <= middleTail && headMiddle <= headTail) {
            return headMiddle;
        }

        if (middleTail <= headMiddle && middleTail <= headTail) {
            return middleTail;
        }

        return headTail;
    }
}
