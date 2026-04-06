public class ZigZagSnake {
    public static void printZigZag(int n) {
        int value = 1;
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 1) {
                // odd rows: left → right
                for (int j = 1; j <= n; j++) {
                    System.out.print(value++ + " ");
                }
            } else {
                // even rows: right → left
                int start = value + n - 1;
                for (int j = 1; j <= n; j++) {
                    System.out.print(start-- + " ");
                }
                value += n;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int size = 5;
        printZigZag(size);
    }
}