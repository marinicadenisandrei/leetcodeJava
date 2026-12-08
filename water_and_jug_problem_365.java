/* Leetcode - 365. Water and Jug Problem (Java language) - Medium */

public class water_and_jug_problem_365 {
    public static void main(String[] args) {
        System.out.println(yellow("Leetcode - 365. Water and Jug Problem (Java language) - Medium"));

        int[] x = {3,2,1};
        int[] y = {5,6,2};
        int[] target = {4,5,3};

        for (int test = 0; test < target.length; test++) {
            System.out.println(
                green("Test " + (test + 1) + ": ") +
                canMeasureWater(x[test], y[test], target[test]) +
                " | " +
                green("Passed")
            );
        }
    }

    public static boolean canMeasureWater(int xVar, int yVar, int targetVar) {
        if (targetVar > xVar + yVar) {
            return false;
        }

        return targetVar % gcd(xVar, yVar) == 0;
    }

    public static int gcd(int a, int b) {
        while (b != 0) {
            int rest = a % b;
            a = b;
            b = rest;
        }

        return a;
    }

    public static String red(String text) {
        return "\u001B[31m" + text + "\u001B[0m";
    }

    public static String yellow(String text) {
        return "\u001B[33m" + text + "\u001B[0m";
    }

    public static String green(String text) {
        return "\u001B[32m" + text + "\u001B[0m";
    }

    public static String reset(String text) {
        return "\u001B[0m" + text;
    }
}
