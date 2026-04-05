public class BankAccount {

    String accountNumber;
    String holderName;
    double balance;

    BankAccount(String accountNumber, String holderName, double initialBalance){
        this.accountNumber = accountNumber;
        this.holderName    = holderName;
        this.balance       = initialBalance;
        System.out.println(" Account created for: " + holderName);
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(" Deposited: " + amount );
            System.out.println("   New Balance: " + balance );
        } else {
            System.out.println(" Invalid amount!!!");
        }
    }

    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println(" Insufficient balance!");
            System.out.println("   You want: " + amount + " | Available: " + balance);
        } else if (amount <= 0) {
            System.out.println(" Invalid amount!");
        } else {
            balance -= amount;
            System.out.println(" Withdrawn: " + amount);
            System.out.println("   Remaining Balance: " + balance);
        }
    }

    void showBalance() {
        System.out.println("─────────────────────────");
        System.out.println(" Account: " + accountNumber);
        System.out.println(" Holder : " + holderName);
        System.out.println(" Balance: " + balance + " BDT");
        System.out.println("─────────────────────────");
    }

    public static void main(String[] args) {
        BankAccount X = new BankAccount("1234", "Sajjad", 10);

        System.out.println();
        X.showBalance();

        System.out.println();
        X.deposit(5000);

        System.out.println();
        X.withdraw(3000);

        System.out.println();
        X.withdraw(20000);

        System.out.println();
        X.showBalance();
    }
}
