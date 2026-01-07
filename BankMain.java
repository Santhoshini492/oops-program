class BankAccount {

   
    int accountNumber;
    double balance;

 
    BankAccount() {
        accountNumber = 1001;
        balance = 0.0;
    }

 
    BankAccount(int accNo, double initialBalance) {
        accountNumber = accNo;
        balance = initialBalance;
    }


    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

  
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
        } else {
            System.out.println("Insufficient balance");
        }
    }

   
    void displayAccount() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

public class BankMain {
    public static void main(String[] args) {

       
        BankAccount acc1 = new BankAccount();
        acc1.displayAccount();
        System.out.println();

        
        BankAccount acc2 = new BankAccount(2002, 5000);
        acc2.deposit(1500);
        acc2.withdraw(2000);
        acc2.displayAccount();
    }
}
