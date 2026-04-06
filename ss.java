public class ss{
    void printNumbers(int n){
        if (n>5) {
            return;
        }
        System.out.println(n);
        printNumbers(n+1);
    }
    public static void main(String args []){
        ss obj = new ss();
        obj.printNumbers(1);
    }
}




