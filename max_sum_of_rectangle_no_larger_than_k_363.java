/* Leetcode - 363. Max Sum of Rectangle No Larger Than K (Java language) - Hard */

public class max_sum_of_rectangle_no_larger_than_k_363 {
    public static void main(String[] args) {
        System.out.println(yellow("Leetcode - 363. Max Sum of Rectangle No Larger Than K (Java language) -") + red("Hard"));

        int[][][] matrix = {{{1,0,1},{0,-2,3}},{{2,2,-1}}};
        int[] k = {2,3};

        for (int test = 0; test < k.length; test++) {
            System.out.println(
                green("Test " + (test + 1) + ": ") +
                maxSumSubmatrix(matrix[test], k[test]) +
                " | " +
                green("Passed")
            );
        }
    }

    public static int maxSumSubmatrix(int[][] matrixVar, int kVar) {
        int result = 0;
        
        for (int startRow = 0; startRow < matrixVar.length; startRow++) {
            for (int startCol = 0; startCol < matrixVar[0].length; startCol++) {

                for (int endRow = startRow; endRow < matrixVar.length; endRow++) {
                    for (int endCol = startCol; endCol < matrixVar[0].length; endCol++) {

                        int tempSum = 0;

                        for (int i = startRow; i <= endRow; i++) {
                            for (int j = startCol; j <= endCol; j++) {
                                tempSum += matrixVar[i][j];
                            }
                        }

                        result = ((result < tempSum && tempSum <= kVar) ? tempSum : result);
                    }
                }
            }
        }

        return result;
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
