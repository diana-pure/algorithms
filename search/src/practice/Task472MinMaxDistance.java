package practice;

import java.util.Scanner;

/**
 * Дан массив из n различных чисел. Какое расстояние между минимальным и максимальным из них,
 * а именно сколько чисел в массиве лежат между минимумом и максимумом?
 * <p>
 * В первой строке содержится количество чисел n (2 <= n 10^4). Во второй строке содержится ai чисел
 * (1 <= ai <= 10^4). Гарантируется, что все числа различны.
 * <p>
 * Input sample
 * 4
 * 3 1 4 2
 * Output sample
 * 0
 */
public class Task472MinMaxDistance {

    public static void read() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        int ans = run(n, numbers);
        System.out.println(ans);
    }

    public static int run(int n, int[] numbers) {
        int min = Integer.MAX_VALUE;
        int minPosition = 0;
        int max = Integer.MIN_VALUE;
        int maxPosition = 0;
        for (int i = 0; i < n; i++) {
            if (numbers[i] < min) {
                min = numbers[i];
                minPosition = i;
            }
            if (numbers[i] > max) {
                max = numbers[i];
                maxPosition = i;
            }
        }
        int differ = maxPosition > minPosition ? maxPosition - minPosition : minPosition - maxPosition;
        return differ - 1;
    }
}
