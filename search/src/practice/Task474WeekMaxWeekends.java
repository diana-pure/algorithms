package practice;

import java.util.Scanner;

/**
 * В некотором государстве год состоит из
 * N
 * N дней, причём неделя состоит из
 * w
 * w подряд идущих рабочих дней. Профсоюзы требуют, чтобы после
 * w
 * w рабочих дней было добавлено
 * h
 * h выходных дней, тем самым неделя будет состоять из w+h дней – сначала w рабочих дней, затем h выходных, снова w
 * рабочих дней, затем h выходных и т.д. Последняя неделя может быть неполной (если N не делится на w+h), тогда в
 * неполной неделе сначала идут рабочие дни (не более w), затем выходные.
 * <p>
 * Олигархи согласны на такую реформу календаря, но настаивают, чтобы общее число рабочих дней в году было не менее M.
 * Определите, какое наибольшее число выходных дней в каждой неделе можно добавить в календарь так, чтобы выполнить требования олигархов.
 * <p>
 * Программа получает на вход три целых числа N, M, w, записанных в одной строке через пробел.
 * N — количество дней в году, M — минимальное общее число рабочих дней в году, w — число рабочих дней в одной неделе.
 * 1⩽N⩽10^18, 1 ⩽ M ⩽ N 1⩽M⩽N, 1 ⩽ w < M 1⩽w<M.
 * <p>
 * Программа должна вывести одно целое число — максимальное число выходных дней, которое можно добавить в неделю так,
 * что общее число рабочих дней в году будет не менее M.
 */
public class Task474WeekMaxWeekends {
    public static void read() {
        var scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        int w = scanner.nextInt();
        var result = run(n, m, w);
        System.out.println(result);
    }

    public static int run(int year, int workTotal, int work) {
        if (year == workTotal) {
            return 0;
        }
        int holidays = 0;
        int minWeeks = workTotal / work;
        int workTail = workTotal % work;
        int longWeek = (year - workTail) / minWeeks;
        holidays = longWeek - work;
        //bin search 0 .. maxWeeks
        return holidays;
    }
}
