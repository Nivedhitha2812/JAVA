public class BoundaryCheck {
    public static boolean inRangeExcludingFive(int x) {
        return x >= 1 && x <= 9 && x != 5;
    }

    public static void main(String[] args) {
        for (int i = 0; i <= 10; i++) {
            System.out.printf("%d → %b%n", i, inRangeExcludingFive(i));
        }
    }
}