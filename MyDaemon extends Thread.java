class MyDaemon extends Thread
{
    public void run() {
        while (true) {
            System.out.println("Daemon thread is running");
        }
    }
    public static void main(String[] args){
        MyDaemon t1 = new MyDaemon();
        t1.setDaeon(true);
        t1.start();
        System.out.println("Main thread is finished");
    }
}