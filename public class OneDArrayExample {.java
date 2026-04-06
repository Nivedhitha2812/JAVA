public class OneDArrayExample {
    public static void main(String[] args) {
        int[] numbers = new int[5];  
        numbers[0] = 10;
        numbers[1] = 20;
        numbers[2] = 30;
        numbers[3] = 40;
        numbers[4] = 50;
        System.out.println("Element at index 2: " + numbers[2]);
        System.out.println("All elements:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("numbers[" + i + "] = " + numbers[i]);
        }
        System.out.println("Using enhanced for‑loop:");
        for (int value : numbers) {
            System.out.println(value);
        }
    }
}
