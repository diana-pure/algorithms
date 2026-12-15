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
 * 1⩽N⩽10^18, 1⩽M⩽N, 1⩽w<M.
 * <p>
 * Программа должна вывести одно целое число — максимальное число выходных дней, которое можно добавить в неделю так,
 * что общее число рабочих дней в году будет не менее M.
 */
public class Task474WeekMaxWeekends {
    public static void read() {
        var scanner = new Scanner(System.in);
        long n = scanner.nextLong();
        long m = scanner.nextLong();
        long w = scanner.nextLong();
        long result = run(n, m, w);
        System.out.println(result);
    }

    public static long run(long yearDays, long workDaysTotal, long workDaysInWeek) {
        if (yearDays == workDaysTotal) {
            return 0;
        }
        long lower = 0;
        long upper = yearDays - workDaysTotal;
        do {
            long middle = lower + (upper - lower) / 2;
            long c = checkHolidays(yearDays, workDaysTotal, workDaysInWeek, middle);
            if (c == 0) {
                upper = middle;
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

    public static long checkHolidays(long yearDays, long workDaysTotalRequired, long workDaysInWeek, long holidayDaysInWeek) {
        long newWeek = workDaysInWeek + holidayDaysInWeek; //4 + 3 = 7
        long weekNumber = yearDays / newWeek; // 25 / 7 = 3
        long yearTail = yearDays % newWeek; //25 % 7 = 4
        long availToWork = yearTail > workDaysInWeek ? workDaysInWeek : yearTail;
        long workDays = weekNumber * workDaysInWeek  + availToWork ; // 3 * 7 + 4 = 25
        long workingMore = workDays - workDaysTotalRequired; // 0 ok, > 0 ok, < 0 less holi
        return workingMore;
    }
}

//(4 + 1) + 4 + 1 + 4 + 1 + 4 + 1 + 4 + [1] -> 20 + 5
//(4 + 2) + 4 + 2 + 4 + 2 + 4 + 2 + [1] -> 17 + 8
//(4 + 3) + 4 + 3 + 4 + 3 + [4] -> 16 + 9
//(4 + 4) + 4 + 4 + 4 + 4 + [1] -> 13 + 12

//3 ok, 4 not ok

// (4 + 5) + (4 + 5) + (4 + 3) -> 12 + 13
// (4 + 4) + (4 + 4) + (4 + 4) + 1 -> 13 + 12
// (4 + 3) + (4 + 3) + (4 + 3) + 4 -> 16 + 9
// (4 + 2) + (4 + 2) + (4 + 2) + (4 + 2) + 1 -> 17 + 8