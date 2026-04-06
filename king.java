public class king {
    int x = 5;

    public int add(int a, int b) {
        return a + b;
    }

    public static void main(String args[]) {
        king myObj = new king(); 
        System.out.println(myObj.x);

        int sum = myObj.add(10, 20);
        System.out.println("Sum of 10 and 20 is: " + sum);
    }
}  