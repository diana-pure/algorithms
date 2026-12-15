package leetcode;

import practice.SuricatRow;
import practice.leetcode.SearchInsertPosition;

import java.util.Arrays;

public class SearchInsertPositionTest {

    public static void main(String[] args) {
        test1();
        test2();
    }

    public static void test1() {
        int[] row = {1, 3, 5, 6};
        int target = 5;
        int expected = 2;
        var result = SearchInsertPosition.run(row, target);
        System.out.println("expected=" + expected + ", result=" + result);
        System.out.println("expected == result: " + (expected == result));
    }

    public static void test2() {
        int[] row = {1, 3, 5, 6};
        int target = 2;
        int expected = 1;
        var result = SearchInsertPosition.run(row, target);
        System.out.println("expected=" + expected + ", result=" + result);
        System.out.println("expected == result: " + (expected == result));
    }
}
