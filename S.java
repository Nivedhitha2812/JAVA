public class S extends Thread {

    public static int amount = 0;
    public static void main(String[] args) {
        S thread = new S();
        thread.start();
        try {
            thread.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }
        System.out.println("Main: " + amount);
        amount++;
        System.out.println("Main: " + amount);
    }

    public void run() {
        try {
            Thread.sleep(2000); 
        } catch (InterruptedException e) {
            System.out.println(e);
        }
        amount++;
        System.out.println("Thread: " + amount);
    }
}