class Student {
    int mark1;
    int mark2;
    int mark3;
    void calculateAverage() {
        int total = mark1 + mark2 + mark3;
        double average = total / 3.0;
        System.out.println("Mark 1: " + mark1);
        System.out.println("Mark 2: " + mark2);
        System.out.println("Mark 3: " + mark3);
        System.out.println("Total: " + total);
        System.out.println("Average: " + average);
    }
}
public class Main {
    public static void main(String[] args) {
        Student obj = new Student(); 
        obj.mark1 = 70;
        obj.mark2 = 85;
        obj.mark3 = 90; 
        obj.calculateAverage(); 
    }
}