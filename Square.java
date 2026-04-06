class Square {
    int side;
    Square(int s) {
        side = s;
    }

    void calculate() {
        int area = side * side;
        int perimeter = 4 * side;

        System.out.println("Side of Square: " + side);
        System.out.println("Area of Square: " + area);
        System.out.println("Perimeter of Square: " + perimeter);
    }
}

public class Main {
    public static void main(String[] args) {
        Square obj = new Square(4); 
        obj.calculate(); 
    }
}
    