import practice.Task472;

public class Task472Test {

    public static void main(String[] args) {
//        test1();
        test3();
    }

    public static void test1() {
        int n = 4;
        int[] numbers = {3, 1, 4, 2};
        int expected = 0;
        var result = Task472.run(n, numbers);
        System.out.println("expected=" + expected + ", actual=" + result + "\nresult == expected: " + (expected == result));
        System.out.println();
    }

    public static void test2() {
        int n = 6;
        int[] numbers = {1, 5, 4, 3, 2, 12};
        int expected = 4;
        var result = Task472.run(n, numbers);
        System.out.println("expected=" + expected + ", actual=" + result + "\nresult == expected: " + (expected == result));
        System.out.println();
    }

    public static void test3() {
        int n = 2;
        int[] numbers = {Integer.MAX_VALUE, Integer.MIN_VALUE};
        int expected = 0;
        var result = Task472.run(n, numbers);
        System.out.println("expected=" + expected + ", actual=" + result + "\nresult == expected: " + (expected == result));
        System.out.println();
    }
}
