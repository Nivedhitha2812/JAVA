
import javax.sound.sampled.SourceDataLine;

public class SubstringExample {
    public static void main(String[] args) {
        String original = "Hello, Welcome to Our Coding Class!";
        String another = "hello, welcome to our coding class!";
        String spaced = "  Hello World  ";
        String substring = original.substring(7, 14);
        System.out.println("substring(7, 14): " + substring);
        boolean isEqual = original.equals(another);
        System.out.println("equals(): " + isEqual);
        boolean isEqualIgnoreCase = original.equalsIgnoreCase(another);
        System.out.println("equalsIgnoreCase(): " + isEqualIgnoreCase);
        String lowercase = original.toLowerCase();
        System.out.println("toLowerCase(): " + lowercase);
        String uppercase = original.toUpperCase();
        System.out.println("toUpperCase(): " + uppercase);
        boolean contains = original.contains("Coding");
        System.out.println("contains('Coding'): " + contains);
        String replaced = original.replace("Hello", "Hi");
        System.ot.println("replace('Hello', 'Hi'): " + replaced);
        String trimmed = spaced.trim();
        System.out.println("trim(): '" + trimmed + "'");
        String[] splitArray = original.split(" ");
        System.out.println("split(' '): " + java.util.Arrays.toString(splitArray));
        int index = original.indexOf("Welcome");
        System.out.println("indexOf('Welcome'): " + index);
        int lastIndex = original.lastIndexOf("o");
        System.out.println("lastIndexOf('o'): " + lastIndex);
        System.out.println();
       String x="esther";
    }
}