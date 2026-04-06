interface Animal {
    void sound();
}

public class Mainnn {
    public static void main(String[] args) {
        Animal obj = () -> System.out.println("Dog barks");
        /*new Animal() {
            @Override
            public void sound() {
                System.out.println("Dog barks");
            }
        };*/
        obj.sound();
    }
}