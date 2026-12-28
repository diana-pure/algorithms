import practice.Task473SuricatRow;

import java.util.Arrays;

public class Task473SuricatRowTest {

    public static void main(String[] args) {
        test5();
    }

    public static void test1() {
        int[] row = {1, 3, 5, 7, 9};
        int[] suri = {2, 4, 8, 1, 6};

        int[] expected = {1, 2, 4, 0, 3};
        var result = Task473SuricatRow.run(row, suri);
        System.out.println("expected=" + Arrays.toString(expected) + ", result=" + Arrays.toString(result));
        System.out.println("expected == result: " + (Arrays.equals(expected, result)));
    }

    public static void test2() {
        int[] row = {10};
        int[] suri = {2, 10, 20};

        int[] expected = {0, 0, 1};
        var result = Task473SuricatRow.run(row, suri);
        System.out.println("expected=" + Arrays.toString(expected) + ", result=" + Arrays.toString(result));
        System.out.println("expected == result: " + (Arrays.equals(expected, result)));
    }

    public static void test3() {
        int[] row = {10, 20};
        int[] suri = {2, 10, 11, 20, 21};

        int[] expected = {0, 0, 1, 1, 2};
        var result = Task473SuricatRow.run(row, suri);
        System.out.println("expected=" + Arrays.toString(expected) + ", result=" + Arrays.toString(result));
        System.out.println("expected == result: " + (Arrays.equals(expected, result)));
    }

    public static void test4() {
        int[] row = {10, 10};
        int[] suri = {9, 10, 11};

        int[] expected = {0, 0, 2};
        var result = Task473SuricatRow.run(row, suri);
        System.out.println("expected=" + Arrays.toString(expected) + ", result=" + Arrays.toString(result));
        System.out.println("expected == result: " + (Arrays.equals(expected, result)));
    }

    public static void test5() {
        int[] row = {1, 3, 5, 7, 9};
        int[] suri = {0, 2, 4, 6, 8, 10};

        int[] expected = {0, 1, 2, 3, 4, 5};
        var result = Task473SuricatRow.run(row, suri);
        System.out.println("expected=" + Arrays.toString(expected) + ", result=" + Arrays.toString(result));
        System.out.println("expected == result: " + (Arrays.equals(expected, result)));
    }
}
