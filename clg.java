final class clg {

    private final int id;
    private final String name;

    public clg(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}

public class ImmutableExample {

    public static void main(String[] args) {

        clg s = new clg(101, "John");

        System.out.println("Student ID: " + s.getId());
        System.out.println("Student Name: " + s.getName());
    }
}