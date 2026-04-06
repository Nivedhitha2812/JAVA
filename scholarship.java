import.java.util.Scanner;
class scholarship {
    public Static void Main (String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the marks of the student:");
        int marks = sc.nextInt();
        if (marks >= 90) {
            System.out.println("The student is eligible for a scholarship of 100%");
        } else if (marks >= 80) {
            System.out.println("The student is eligible for a scholarship of 50%");
        } else if (marks >= 70) {
            System.out.println("The student is eligible for a scholarship of 25%");
        } else {
            System.out.println("The student is not eligible for a scholarship");
        }
    }
}