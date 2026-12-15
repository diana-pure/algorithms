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

    public static int run(int yearDays, int workDaysTotal, int workDaysInWeek) {
        if (yearDays == workDaysTotal) {
            return 0;
        }
        int lower = 0;
        int upper = yearDays - workDaysTotal;
        do {
            int middle = lower + (upper - lower) / 2;
            int c = checkHolidays(yearDays, workDaysTotal, workDaysInWeek, middle);
            if (c == 0) {
                break;
            }
            if (c < 0) {
                upper = middle - 1;
            }
            if (c > 0) {
                lower = middle + 1;
            }
        } while (lower <= upper);
        return upper;
    }

    public static int checkHolidays(int yearDays, int workDaysTotal, int workDaysInWeek, int holidayDaysInWeek) {
        int fullWeeksInYear = yearDays / (workDaysInWeek + holidayDaysInWeek);
        int yearTailDays = yearDays % (workDaysInWeek + holidayDaysInWeek);
        int workTailDays = workDaysTotal - workDaysInWeek * fullWeeksInYear;
        return yearTailDays - workTailDays;
    }
}
