interface sample{
    void display(int i,int j); }
    public class LegacyExampleee{
        public static void main(String[] args) {
            sample obj = (i,j) -> System.out.println("hii"+i*j);
            obj.display(12,3);
        }
}          