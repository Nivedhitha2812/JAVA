public class CountValueInString {
    public static void main(String[] args) {
        String str = "Hello, welcome to our coding class!";
        char value = 'o'; 
        int count = 0;
        
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == value) {
                count++;
            }
        }
        
        System.out.println("The character '" + value + "' appears " + count + " times in the string.");
    }
}