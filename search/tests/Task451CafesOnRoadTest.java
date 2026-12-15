import binary.Task451CafesOnRoad;

public class Task451CafesOnRoadTest {

    public static void main(String[] args) {
        test5();
    }

    public static void test1() {
        int n = 15;
        int k = 2;
        int m = 3;
        int[] cafes = new int[]{6, 3, 12};
        long start = System.currentTimeMillis();
        var res = Task451CafesOnRoad.calcPossibilityToBuildCafes(n, k, m, cafes);
        System.out.println("time: " + (System.currentTimeMillis() - start) + "ms");
        if (res) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }

    public static void test2() {
        int n = 15;
        int k = 2;
        int m = 1;
        int[] cafes = new int[]{6, 3, 12};
        long start = System.currentTimeMillis();
        var dd = Task451CafesOnRoad.calcPossibilityToBuildCafes(n, k, m, cafes);
        System.out.println("time: " + (System.currentTimeMillis() - start) + "ms");
        if (dd) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }

    public static void test3() {
        int n = 15;
        int k = 2;
        int m = 3;
        int[] cafes = new int[]{};
        long start = System.currentTimeMillis();
        var dd = Task451CafesOnRoad.calcPossibilityToBuildCafes(n, k, m, cafes);
        System.out.println("time: " + (System.currentTimeMillis() - start) + "ms");
        if (dd) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }

    public static void test4() {
        int n = 10;
        int k = 1;
        int m = 1;
        int[] cafes = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9};
        long start = System.currentTimeMillis();
        var dd = Task451CafesOnRoad.calcPossibilityToBuildCafes(n, k, m, cafes);
        System.out.println("time: " + (System.currentTimeMillis() - start) + "ms");
        if (dd) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }

    public static void test5() {
        int n = 10;
        int k = 1;
        int m = 1;
        int[] cafes = new int[]{2, 3, 4, 5, 6, 7, 8, 9};
        long start = System.currentTimeMillis();
        var dd = Task451CafesOnRoad.calcPossibilityToBuildCafes(n, k, m, cafes);
        System.out.println("time: " + (System.currentTimeMillis() - start) + "ms");
        if (dd) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
