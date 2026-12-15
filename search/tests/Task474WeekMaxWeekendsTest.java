import practice.Task474WeekMaxWeekends;

public class Task474WeekMaxWeekendsTest {

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
        test6();
        test7();
        test8();
        test9();
        test10();
        test11();
        test12();
        test13();
        test14();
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
        long yearDays = 1_000_000_000_002L;
        long minWorkDays = 1_000_000_000_001L;
        long oldWeekDays = 1_000_000_000_000L;

        long expected = 1;
        var result = Task474WeekMaxWeekends.run(yearDays, minWorkDays, oldWeekDays);
        System.out.println("expected=" + expected + ", result=" + result);
        System.out.println("expected == result: " + (expected == result));
        System.out.println();
    }

    public static void test7() {
        long yearDays = 12;
        long minWorkDays = 10;
        long oldWeekDays = 5;

        long expected = 1;
        var result = Task474WeekMaxWeekends.run(yearDays, minWorkDays, oldWeekDays);
        System.out.println("expected=" + expected + ", result=" + result);
        System.out.println("expected == result: " + (expected == result));
        System.out.println();
    }

    public static void test8() {
        long yearDays = 11;
        long minWorkDays = 10;
        long oldWeekDays = 5;

        long expected = 1;
        var result = Task474WeekMaxWeekends.run(yearDays, minWorkDays, oldWeekDays);
        System.out.println("expected=" + expected + ", result=" + result);
        System.out.println("expected == result: " + (expected == result));
        System.out.println();
    }

    public static void test9() {
        long yearDays = 1_000_000_000_000_000_000L;
        long minWorkDays = 1_000_000_000_000_000_000L - 1;
        long oldWeekDays = 1_000_000_000_000_000_000L - 2;

        long expected = 1;
        var result = Task474WeekMaxWeekends.run(yearDays, minWorkDays, oldWeekDays);
        System.out.println("expected=" + expected + ", result=" + result);
        System.out.println("expected == result: " + (expected == result));
        System.out.println();
    }

    public static void test10() {
        long yearDays = 1_000_000_000_000_000_000L;
        long minWorkDays = 1_000_000L - 1;
        long oldWeekDays = 1_0;

        long expected = 999999999999000001L;
        var result = Task474WeekMaxWeekends.run(yearDays, minWorkDays, oldWeekDays);
        System.out.println("expected=" + expected + ", result=" + result);
        System.out.println("expected == result: " + (expected == result));
        System.out.println();
    }

    public static void test11() {
        long yearDays = 1_000_000_000_000_000_000L;
        long minWorkDays = 1_000_000_000_000_000_000L;
        long oldWeekDays = 1_000_000_000_000_000_000L - 1;

        long expected = 0;
        var result = Task474WeekMaxWeekends.run(yearDays, minWorkDays, oldWeekDays);
        System.out.println("expected=" + expected + ", result=" + result);
        System.out.println("expected == result: " + (expected == result));
        System.out.println();
    }

    public static void test12() {
        long yearDays = 25;
        long minWorkDays = 13;
        long oldWeekDays = 4;

        long expected = 4;
        var result = Task474WeekMaxWeekends.run(yearDays, minWorkDays, oldWeekDays);
        System.out.println("expected=" + expected + ", result=" + result);
        System.out.println("expected == result: " + (expected == result));
        System.out.println();
    }

    public static void test13() {
        long yearDays = 25;
        long minWorkDays = 16;
        long oldWeekDays = 4;

        long expected = 3;
        var result = Task474WeekMaxWeekends.run(yearDays, minWorkDays, oldWeekDays);
        System.out.println("expected=" + expected + ", result=" + result);
        System.out.println("expected == result: " + (expected == result));
        System.out.println();
    }

    public static void test14() {
        long yearDays = 25;
        long minWorkDays = 15;
        long oldWeekDays = 4;

        long expected = 3;
        var result = Task474WeekMaxWeekends.run(yearDays, minWorkDays, oldWeekDays);
        System.out.println("expected=" + expected + ", result=" + result);
        System.out.println("expected == result: " + (expected == result));
        System.out.println();
    }
}
