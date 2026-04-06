interface sample{
    void display();
}
public class LegacyExample{
    public static void main(String[] args) {
        Animal obj = ()  ->  System.out.println("hii");
        /*sample obj =  new sample() {
            public void display(){
                System.out.println("Hii");
            }
        };/* */
        obj.display();
    }
}