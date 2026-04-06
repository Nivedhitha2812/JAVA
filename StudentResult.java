import java.util.Scanner;

public class StudentResult {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Student Name:");
        String name = sc.nextLine();

        int marks[] = new int[3];
        int total = 0;

        for(int i = 0; i < 3; i++) {
            System.out.println("Enter mark for subject " + (i+1) + ":");
            marks[i] = sc.nextInt();
            total = total + marks[i];
        }

        double average = total / 3.0;
        String grade;

        if(average >= 90)
            grade = "A";
        else if(average >= 75)
            grade = "B";
        else if(average >= 50)
            grade = "C";
        else
            grade = "Fail";

        System.out.println("Student Name: " + name);
        System.out.println("Total Marks: " + total);
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);
    }
}