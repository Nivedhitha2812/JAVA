public class MatrixAddition {
    public static int[][] add(int[][] a, int[][] b) {
        int n = a.length;
        int m = a[0].length;
        int[][] result = new int[n][m];
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                result[i][j] = a[i][j] + b[i][j];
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
            {7, 8, 9},
            {1, 2, 3}
        };
        
        int[][] C = add(A, B);
        printMatrix(C);
    }
}