class Second72{
    class BankAccount {

    int balance = 1000;

    void deposit(int amount) {
        balance = balance + amount;
        System.out.println("Amount deposited: " + amount);
    }

    void withdraw(int amount) {
        balance = balance - amount;
        System.out.println("Amount withdrawn: " + amount);
    }

    void checkBalance() {
        System.out.println("Current balance: " + balance);
    }

    void display() {
        System.out.println("Bank Account Transaction Completed");
    }
}

public class BankMain {

    public static void main(String[] args) {

        BankAccount obj = new BankAccount();

        obj.checkBalance();
        obj.deposit(500);
        obj.withdraw(300);
        obj.checkBalance();
        obj.display();
    }
}
}