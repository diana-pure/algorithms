package practice;

import java.util.Scanner;

/**
 * n сурикатов стоят строем по возрастанию роста. Нам известен рост каждого из них. Некоторые из них зарываются в землю,
 * некоторые забираются на холмики, ростом же считается расстояние от земли до затылка суриката, так что у некоторых рост
 * может быть отрицательным. Так они стоят k дней. Каждый день к ним приходит один сурок. Рост сурка измеряется и сурок
 * интересуется, на какое место в ряд его бы поставили (при этом его туда, разумеется, не ставят, он же сурок, в конце
 * концов, а интересуется он лишь из праздного любопытства). Если его рост совпадает с ростом одного или нескольких
 * сурикатов, то сурка интересует наименьшая возможная позиция. Помогите сурикатам отвечать на глупые вопросы сурков.
 * Кстати, сурикаты нумеруют себя с нуля.
 * <p>
 * В первой строке входных данных даны два числа n, k (1 <= n k <= 100001) Во второй строке дано n целых чисел – рост
 * каждого суриката в порядке строя. В третьей строке записаны k целых чисел – рост каждого пришедшего сурка. Все
 * заданные числа по абсолютному значению не превосходят 10^9.
 * <p>
 * Для каждого из k сурков выведите соответствующие позиции в строю (каждую в отдельной строке).
 * <p>
 * Sample Input:
 * 5 5
 * 1 3 5 7 9
 * 2 4 8 1 6
 * Sample Output:
 * 1
 * 2
 * 4
 * 0
 * 3
 */

public class Task473SuricatRow {
    public static void read() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] row = new int[n];
        int[] suri = new int[k];
        for (int i = 0; i < n; i++) {
            row[i] = sc.nextInt();
        }
        for (int i = 0; i < k; i++) {
            suri[i] = sc.nextInt();
        }
        int[] ans = run(row, suri);
        for (int i = 0; i < k; i++) {
            System.out.println(ans[i]);
        }
    }

    public static int[] run(int[] row, int[] suri) {
        int[] positions = new int[suri.length];
        for (int i = 0; i < suri.length; i++) {
            positions[i] = getPosition(row, suri[i]);
        }
        return positions;
    }

    public static int getPosition(int[] row, int suri) {
        int l = 0;
        int r = row.length - 1;
        do {
            int middle = l + (r - l) / 2;
            if (row[middle] >= suri) {
                r = middle;
            }
            if (row[middle] < suri) {
                l = middle + 1;
            }
        } while (l < r);

        return row[r] < suri ? r + 1 : r;
    }
}
