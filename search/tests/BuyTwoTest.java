import practice.BuyTwo;

public class BuyTwoTest {

    public static void main(String[] args) {
//        test1();
        test2();
    }

    public static void test1() {
        int s = 2;
        int a = 1;
        int b = 1;
        long expected = 3L;
        var result = BuyTwo.howMany(s, a, b);
        System.out.println("result == expected: " + (expected == result));
    }

    public static void test2() {
        int s = 2;
        int a = 1;
        int b = 2;
        long expected = 2L;
        var result = BuyTwo.howMany(s, a, b);
        System.out.println("result == expected: " + (expected == result));
    }
}
