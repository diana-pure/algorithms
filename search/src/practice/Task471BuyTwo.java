package practice;

import java.util.Scanner;

/**
 * В магазине продаются два типа товаров. Каждый из товаров первого типа стоит a рублей, а каждый из товаров второго типа
 * – b рублей. Напишите программу, которая считает количество способов потратить в магазине ровно n рублей. Иными словами,
 * программа должна вычислять количество пар неотрицательных целых чисел (x, y) для которых выполнено равенство ax + by = n.
 * <p>
 * В единственной строке входных данных даны три целых числа n, a, b (1 <= n a b <= 10^5) – общее количество потраченных
 * денег и стоимости товаров каждого из двух типов.
 * <p>
 * Sample Input:
 * 2 1 1
 * Sample Output:
 * 3
 */

public class Task471BuyTwo {
    public static void howMany() {
        Scanner sc = new Scanner(System.in);
        int s = sc.nextInt();
        int a = sc.nextInt();
        int b = sc.nextInt();

        long ans = howMany(s, a, b);
        System.out.println(ans);
    }

    public static long howMany(int s, int a, int b) {
        if ((a > s) && (b > s)) {
            return 0L;
        }
        int counter = 0;
        if (a + b > s) {
            if (((s % a) == 0)) {
                counter++;
            }
            if (((s % b) == 0)) {
                counter++;
            }
            return counter;

        }
        int aLevel = s / a;
        for (int i = 0; i <= aLevel; i++) { // i 0 2
            int j = (s - a * i) % b;
            if (j == 0) {
                counter++;
            }
        }
        return counter;
    }
}
