public class BankAccount {
    int balance;

    void deposit() {
        int depositAmount = 2000; // local variable
        balance += depositAmount;
        System.out.println("Current Balance: " + (balance - depositAmount));
        System.out.println("Deposit Amount: " + depositAmount);
        System.out.println("Updated Balance: " + balance);
    }

    public static void main(String[] args) {
        BankAccount bank = new BankAccount();
        bank.balance = 10000;
        bank.deposit();
    }
}
