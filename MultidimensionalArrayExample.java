public class MultidimensionalArrayExample {
    public static void main(String[] args) {    public class KadaneAlgorithm {
        public static int maxSubArray(int[] nums) {
            if (nums == null || nums.length == 0) {
                return 0;
            }
            
            int maxSoFar = nums[0];
            int maxEndingHere = nums[0];
            
            for (int i = 1; i < nums.length; i++) {
                maxEndingHere = Math.max(nums[i], maxEndingHere + nums[i]);
                maxSoFar = Math.max(maxSoFar, maxEndingHere);
            }
            
            return maxSoFar;
        }
        
        public static void main(String[] args) {
            int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
            System.out.println("Maximum subarray sum: " + maxSubArray(nums));
        }
    }
        int[][] matrix = { {1, 2, 3}, {4, 5, 6}, {7, 8, 9} };
        System.out.println("=== Original Matrix ===");
        printMatrix(matrix);
        System.out.println("\nElement at [0][1]: " + matrix[0][1]);
        System.out.println("Element at [2][2]: " + matrix[2][2]);
        System.out.println("\n=== Using Traditional Loop ===");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("\n=== Using Enhanced For Loop ===");
        for (int[] row : matrix) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }
        System.out.println("\n=== 3x3 Array (default values) ===");
        int[][] arr = new int[3][3];
        printMatrix(arr);
        System.out.println("\n=== Jagged Array ===");
        int[][] jagged = { {1, 2}, {3, 4, 5}, {6} };
        for (int[] row : jagged) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
    
    static void printMatrix(int[][] arr) {
        for (int[] row : arr) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}