import java.util.*;

class BankAccount {
    private String accountHolder;
    private String accountNumber;
    private double balance;

    public BankAccount(String accountHolder, String accountNumber, double initialBalance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("₹" + amount + " deposited. Current Balance: ₹" + balance);
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("₹" + amount + " withdrawn. Current Balance: ₹" + balance);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    public void checkBalance() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: ₹" + balance);
    }

    public String getAccountNumber() {
        return accountNumber;
    }
}

public class BankingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, BankAccount> accounts = new HashMap<>();

        while (true) {
            System.out.println("\n===== Banking System Menu =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();  // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Account Holder Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Account Number: ");
                    String accNo = sc.nextLine();
                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();
                    accounts.put(accNo, new BankAccount(name, accNo, balance));
                    System.out.println("✅ Account created successfully!");
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    String depAcc = sc.nextLine();
                    if (accounts.containsKey(depAcc)) {
                        System.out.print("Enter amount to deposit: ");
                        double amt = sc.nextDouble();
                        accounts.get(depAcc).deposit(amt);
                    } else {
                        System.out.println("❌ Account not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    String wAcc = sc.nextLine();
                    if (accounts.containsKey(wAcc)) {
                        System.out.print("Enter amount to withdraw: ");
                        double amt = sc.nextDouble();
                        accounts.get(wAcc).withdraw(amt);
                    } else {
                        System.out.println("❌ Account not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    String bAcc = sc.nextLine();
                    if (accounts.containsKey(bAcc)) {
                        accounts.get(bAcc).checkBalance();
                    } else {
                        System.out.println("❌ Account not found!");
                    }
                    break;

                case 5:
                    System.out.println("👋 Exiting... Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
