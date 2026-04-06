@FunctionalInterface
interface Animal {
    void sound();  
}

public class cat {
    public static void main(String[] args) {
        Animal obj = () -> {
            System.out.println("Dog barks");
        };

        obj.sound();
    }
}