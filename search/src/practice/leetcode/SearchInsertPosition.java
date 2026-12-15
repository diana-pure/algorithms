package practice.leetcode;

import java.util.Scanner;

/**
 * Given a sorted array of distinct integers and a target value, return the index if the target is found.
 * If not, return the index where it would be if it were inserted in order.
 * <p>
 * Constraints:
 * 1 <= nums.length <= 104
 * -104 <= nums[i] <= 104
 * nums contains distinct values sorted in ascending order.
 * -104 <= target <= 104
 * <p>
 * Sample Input:
 * [1,3,5,6], 5
 * Sample Output:
 * 2
 * Sample Input:
 * [1,3,5,6], 2
 * Sample Output:
 * 1
 */

public class SearchInsertPosition {

    public static int run(int[] row, int target) {
        int l = 0;
        int r = row.length - 1;
        do {
            int middle = l + (r - l) / 2;
            if (row[middle] >= target) {
                r = middle;
            }
            if (row[middle] < target) {
                l = middle + 1;
            }
        } while (l < r);

        return row[r] < target ? r + 1 : r;
    }
}
