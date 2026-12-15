import practice.SuricatRow;

import java.util.Arrays;

public class SuricatRowTest {

    public static void main(String[] args) {
        test4();
    }

    public static void test1() {
        int n = 5;
        int k = 5;
        int[] row = {1, 3, 5, 7, 9};
        int[] suri = {2, 4, 8, 1, 6};

        int[] expected = {1, 2, 4, 0, 3};
        var result = SuricatRow.run(row, suri);
        System.out.println("expected=" + Arrays.toString(expected) + ", result=" + Arrays.toString(result));
        System.out.println("expected == result: " + (Arrays.equals(expected, result)));
    }

    public static void test2() {
        int n = 1;
        int k = 3;
        int[] row = {10};
        int[] suri = {2, 10, 20};

        int[] expected = {0, 0, 1};
        var result = SuricatRow.run(row, suri);
        System.out.println("expected=" + Arrays.toString(expected) + ", result=" + Arrays.toString(result));
        System.out.println("expected == result: " + (Arrays.equals(expected, result)));
    }

    public static void test3() {
        int n = 2;
        int k = 5;
        int[] row = {10, 20};
        int[] suri = {2, 10, 11, 20, 21};

        int[] expected = {0, 0, 1, 1, 2};
        var result = SuricatRow.run(row, suri);
        System.out.println("expected=" + Arrays.toString(expected) + ", result=" + Arrays.toString(result));
        System.out.println("expected == result: " + (Arrays.equals(expected, result)));
    }

    public static void test4() {
        int n = 2;
        int k = 3;
        int[] row = {10, 10};
        int[] suri = {9, 10, 11};

        int[] expected = {0, 0, 2};
        var result = SuricatRow.run(row, suri);
        System.out.println("expected=" + Arrays.toString(expected) + ", result=" + Arrays.toString(result));
        System.out.println("expected == result: " + (Arrays.equals(expected, result)));
    }
}
