package leetcode;

import practice.leetcode.RemoveMinMaxFromArray;

public class RemoveMinMaxFromArrayTest {

    public static void main(String[] args) {
        test1();
        test2();
        test4();
    }

    public static void test1() {
        int[] numbers = {2, 10, 7, 5, 4, 1, 8, 6};
        int expected = 5;
        var result = RemoveMinMaxFromArray.minimumDeletions(numbers);
        System.out.println("expected=" + expected + ", actual=" + result + "\nresult == expected: " + (expected == result));
        System.out.println();
    }

    public static void test2() {
        int[] numbers = {2};
        int expected = 1;
        var result = RemoveMinMaxFromArray.minimumDeletions(numbers);
        System.out.println("expected=" + expected + ", actual=" + result + "\nresult == expected: " + (expected == result));
        System.out.println();
    }

    public static void test3() {
        int[] numbers = {2, 10};
        int expected = 2;
        var result = RemoveMinMaxFromArray.minimumDeletions(numbers);
        System.out.println("expected=" + expected + ", actual=" + result + "\nresult == expected: " + (expected == result));
        System.out.println();
    }

    public static void test4() {
        int[] numbers = {0, -4, 19, 1, 8, -2, -3, 5};
        int expected = 3;
        var result = RemoveMinMaxFromArray.minimumDeletions(numbers);
        System.out.println("expected=" + expected + ", actual=" + result + "\nresult == expected: " + (expected == result));
        System.out.println();
    }
}
