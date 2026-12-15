import practice.Task474WeekMaxWeekends;

public class Task474WeekMaxWeekendsTest {

    public static void main(String[] args) {
        test5();
        test6();
        test3();
    }

    public static void test1() {
        int yearDays = 365;
        int minWorkDays = 260;
        int oldWeekDays = 5;

        int expected = 2;
        var result = Task474WeekMaxWeekends.run(yearDays, minWorkDays, oldWeekDays);
        System.out.println("expected=" + expected + ", result=" + result);
        System.out.println("expected == result: " + (expected == result));
        System.out.println();
    }

    public static void test2() {
        int yearDays = 100;
        int minWorkDays = 70;
        int oldWeekDays = 8;

        int expected = 3;
        var result = Task474WeekMaxWeekends.run(yearDays, minWorkDays, oldWeekDays);
        System.out.println("expected=" + expected + ", result=" + result);
        System.out.println("expected == result: " + (expected == result));
        System.out.println();
    }

    public static void test3() {
        int yearDays = 10;
        int minWorkDays = 3;
        int oldWeekDays = 2;

        int expected = 7;
        var result = Task474WeekMaxWeekends.run(yearDays, minWorkDays, oldWeekDays);
        System.out.println("expected=" + expected + ", result=" + result);
        System.out.println("expected == result: " + (expected == result));
        System.out.println();
    }

    public static void test4() {
        int yearDays = 2;
        int minWorkDays = 2;
        int oldWeekDays = 1;

        int expected = 1;
        var result = Task474WeekMaxWeekends.run(yearDays, minWorkDays, oldWeekDays);
        System.out.println("expected=" + expected + ", result=" + result);
        System.out.println("expected == result: " + (expected == result));
        System.out.println();
    }

    public static void test5() {
        int yearDays = 4;
        int minWorkDays = 3;
        int oldWeekDays = 2;

        int expected = 1;
        var result = Task474WeekMaxWeekends.run(yearDays, minWorkDays, oldWeekDays);
        System.out.println("expected=" + expected + ", result=" + result);
        System.out.println("expected == result: " + (expected == result));
        System.out.println();
    }
    public static void test6() {
        long yearDays = 1000000000002L;
        long minWorkDays = 1000000000001L;
        long oldWeekDays = 1000000000000L;

        long expected = 1;
        var result = Task474WeekMaxWeekends.run(yearDays, minWorkDays, oldWeekDays);
        System.out.println("expected=" + expected + ", result=" + result);
        System.out.println("expected == result: " + (expected == result));
        System.out.println();
    }
}
