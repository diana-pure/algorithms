import practice.Task474WeekMaxWeekends;

public class Task474WeekMaxWeekendsTest {

    public static void main(String[] args) {
        test1();
        test2();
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
}
