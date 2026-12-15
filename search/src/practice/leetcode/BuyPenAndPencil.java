package practice.leetcode;

/**
 * You are given an integer total indicating the amount of money you have. You are also given two integers cost1 and cost2
 * indicating the price of a pen and pencil respectively. You can spend part or all of your money to buy multiple quantities
 * (or none) of each kind of writing utensil.
 * <p>
 * Return the number of distinct ways you can buy some number of pens and pencils.
 * <p>
 * Sample Input:
 * total = 20, cost1 = 10, cost2 = 5
 * Sample Output:
 * 9
 * <a href="https://leetcode.com/problems/number-of-ways-to-buy-pens-and-pencils/">...</a>
 */

public class BuyPenAndPencil {
    public static long waysToBuyPensPencils(int total, int cost1, int cost2) {
        long counter = 0;
        if ((cost1 > total) && (cost2 > total)) {
            return ++counter; // 0 0
        }
        int restLevel = 0;
        if ((cost1 <= total) && (cost2 > total)) {
            restLevel = total / cost1;
            counter = restLevel + 1;
        }
        if ((cost1 > total) && (cost2 <= total)) {
            restLevel = total / cost2;
            counter = restLevel + 1;
        }
        if ((cost1 <= total) && (cost2 <= total)) {
            int cost1Level = total / cost1;
            for (int i = 0; i <= cost1Level; i++) {
                restLevel = (total - cost1 * i) / cost2;
                counter += restLevel + 1;
            }
        }
        return counter;
    }
}
