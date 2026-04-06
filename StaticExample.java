class Student {

    String name;
    int rollNo;

    static String college = "ABC College";

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("College: " + college);
    }
}

public class StaticExample {

    public static void main(String[] args) {

        Student s1 = new Student();
        s1.name = "SHALINI";
        s1.rollNo = 192311434;

        Student s2 = new Student();
        s2.name = "NIVE";
        s2.rollNo = 192311435;

        s1.display();
        s2.display();
    }
}