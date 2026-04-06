class Rectangle {
    int length;
    int breadth;
    Rectangle(int l, int b) {
        length = l;
        breadth = b;
    }
    void display() {
        int area = length * breadth;
        int perimeter = 2 * (length + breadth);

        System.out.println("Area of Rectangle: " + area);
        System.out.println("Perimeter of Rectangle: " + perimeter);
    }
}
public class Main {
    public static void main(String[] args) {
        Rectangle obj = new Rectangle(10, 5); 
        obj.display(); 
    }
}
