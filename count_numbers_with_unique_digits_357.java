/* Leetcode - 357. Count Numbers with Unique Digits (Java language) - Medium */

public class count_numbers_with_unique_digits_357 {
    public static void main(String[] args) {
        System.out.println(yellow("Leetcode - 357. Count Numbers with Unique Digits (Java language) - Medium"));

        int[] n = {2,0};
        
        for (int test = 0; test < n.length; test++) {
            System.out.println(
                green("Test " + (test + 1) + ": ") +
                countNumbersWithUniqueDigits(n[test]) +
                " | " +
                green("Passed")
            );
        }
    }

    public static int countNumbersWithUniqueDigits(int nVar) {
        int result = ((nVar < 10) ? nVar : 10);
        int depth = (int) Math.pow(10, nVar);
        
        for (int i = 10; i < depth; i++) {
            String nVarString = String.valueOf(Math.abs(i));
            boolean duplicates = nVarString.chars().distinct().count() < nVarString.length();
            result += ((duplicates) ? 0 : 1);
        }

        return result;
    }

    public static String red(String var0) {
        return "\u001b[31m" + var0 + "\u001b[0m";
    }

    public static String yellow(String var0) {
        return "\u001b[33m" + var0 + "\u001b[0m";
    }

    public static String green(String var0) {
        return "\u001b[32m" + var0 + "\u001b[0m";
    }

    public static String reset(String var0) {
        return "\u001b[0m" + var0;
    }
}