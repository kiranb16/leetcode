package leetcode;

public class MatrixDiagonalSum {
    public static void main(String[] args) {

        int[][] mat = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        System.out.println(diagonalSum(mat));
    }

    private static int diagonalSum(int[][] mat) {
       int n= mat.length;
        System.out.println("mat length "+mat.length);
        int sum = 0;
        for(int i=0; i<n; i++){
            sum += mat[i][i];               // Primary diagonal
            sum += mat[i][n - 1 - i];       // Secondary diagonal
        }
        if (n % 2 == 1) {
            sum -= mat[n / 2][n / 2];
        }

        return sum;
    }
}

