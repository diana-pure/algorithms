import practice.Task474WeekMaxWeekends;

public class Task474WeekMaxWeekendsTest {

    public static void main(String[] args) {
        test1();
    }

    public static void test1() {
        int yearDays = 365;
        int oldWeekDays = 5;
        int minWorkDays = 260;

        int expected = 2;
        var result = Task474WeekMaxWeekends.run(yearDays, minWorkDays, oldWeekDays);
        System.out.println("expected=" + expected + ", result=" + result);
        System.out.println("expected == result: " + (expected == result));
    }
    public static void test2() {
        int yearDays = 100;
        int oldWeekDays = 70;
        int minWorkDays = 8;

        int expected = 3;
        var result = Task474WeekMaxWeekends.run(yearDays, minWorkDays, oldWeekDays);
        System.out.println("expected=" + expected + ", result=" + result);
        System.out.println("expected == result: " + (expected == result));
    }
}
