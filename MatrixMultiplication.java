public class MatrixMultiplication {
    public static int[][] multiply(int[][] a, int[][] b) {
        int n = a.length;
        int p = a[0].length; 
        int m = b[0].length;
        int[][] result = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                int sum = 0;
                for (int k = 0; k < p; k++) {
                    sum += a[i][k] * b[k][j];
                }
                result[i][j] = sum;
            }
        }
        return result;
    }
    public static void printMatrix(int[][] mat) {
        for (int[] row : mat) {
            for (int v : row) {
                System.out.print(v + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int[][] A = {
            {1, 2, 3},
            {4, 5, 6}
        };
        int[][] B = {
            {7, 8},
            {9, 10},
            {11, 12}
        };

        int[][] C = multiply(A, B);
        printMatrix(C);
    }
}