package leetcode;

import practice.leetcode.BuyPenAndPencil;

public class BuyPenAndPencilTest {

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
        test6();
        test7();
    }

    public static void test1() {
        int total = 20;
        int cost1 = 10;
        int cost2 = 5;
        long expected = 9;
        var result = BuyPenAndPencil.waysToBuyPensPencils(total, cost1, cost2);
        System.out.println("total=" + total + ", cost1=" + cost1 + ", cost2=" + cost2);
        System.out.println("expected=" + expected + ", actual=" + result + "\nresult == expected: " + (expected == result));
        System.out.println();
    }

    public static void test2() {
        int total = 5;
        int cost1 = 10;
        int cost2 = 10;
        long expected = 1;
        var result = BuyPenAndPencil.waysToBuyPensPencils(total, cost1, cost2);
        System.out.println("total=" + total + ", cost1=" + cost1 + ", cost2=" + cost2);
        System.out.println("expected=" + expected + ", actual=" + result + "\nresult == expected: " + (expected == result));
        System.out.println();
    }

    public static void test3() {
        int total = 10;
        int cost1 = 1;
        int cost2 = 10;
        long expected = 3;
        var result = BuyPenAndPencil.waysToBuyPensPencils(total, cost1, cost2);
        System.out.println("total=" + total + ", cost1=" + cost1 + ", cost2=" + cost2);
        System.out.println("expected=" + expected + ", actual=" + result + "\nresult == expected: " + (expected == result));
        System.out.println();
    }

    /**
     * Case: (0, 0)
     */
    public static void test4() {
        int total = 10;
        int cost1 = 100;
        int cost2 = 20;
        long expected = 1;
        var result = BuyPenAndPencil.waysToBuyPensPencils(total, cost1, cost2);
        System.out.println("total=" + total + ", cost1=" + cost1 + ", cost2=" + cost2);
        System.out.println("expected=" + expected + ", actual=" + result + "\nresult == expected: " + (expected == result));
        System.out.println();
    }

    /**
     * Case: (0, 0), (0, 1)
     */
    public static void test5() {
        int total = 10;
        int cost1 = 9;
        int cost2 = 20;
        long expected = 2;
        var result = BuyPenAndPencil.waysToBuyPensPencils(total, cost1, cost2);
        System.out.println("total=" + total + ", cost1=" + cost1 + ", cost2=" + cost2);
        System.out.println("expected=" + expected + ", actual=" + result + "\nresult == expected: " + (expected == result));
        System.out.println();
    }

    /**
     * Case: (0, 0), (0, 1), (1, 0)
     */
    public static void test6() {
        int total = 1;
        int cost1 = 1;
        int cost2 = 1;
        long expected = 3;
        var result = BuyPenAndPencil.waysToBuyPensPencils(total, cost1, cost2);
        System.out.println("total=" + total + ", cost1=" + cost1 + ", cost2=" + cost2);
        System.out.println("expected=" + expected + ", actual=" + result + "\nresult == expected: " + (expected == result));
        System.out.println();
    }

    /**
     * Case: Big sum
     */
    public static void test7() {
        int total = 1000000;
        int cost1 = 1;
        int cost2 = 1;
        long expected = 500001500001L;
        long start = System.currentTimeMillis();
        var result = BuyPenAndPencil.waysToBuyPensPencils(total, cost1, cost2);
        System.out.println("total=" + total + ", cost1=" + cost1 + ", cost2=" + cost2);
        System.out.println("expected=" + expected + ", actual=" + result + "\nresult == expected: " + (expected == result));
        System.out.println("time: " + (System.currentTimeMillis() - start) + "ms");
        System.out.println();
    }

}
