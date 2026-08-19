
public class Bank {

    String bankName;
    int userId;
    String userName;
    long accountNumber;
    String accountType;
    double balance;

    // Constructor
    Bank(String bankName,
            int userId,
            String userName,
            long accountNumber,
            String accountType,
            double balance) {

        this.bankName = bankName;
        this.userId = userId;
        this.userName = userName;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
    }

    // Display Bank Details
    void displayBankDetails() {
        System.out.println("Bank Name : " + bankName);
    }

    // Display User Details
    void displayUserDetails() {
        System.out.println("User Id : " + userId);
        System.out.println("User Name : " + userName);
    }

    // Display Account Details
    void displayAccountDetails() {
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account type : " + accountType);
        System.out.println("Current Balance : " + balance);
    }

    // Create Account Summary
    String createAccountSummary() {

        return "Bank Name : " + bankName
                + "\nUser name : " + userName
                + "\nAccount number : " + accountNumber
                + "\nAccount type : " + accountType
                + "\nBalance : " + balance;
    }

    // Check Minimum Balance
    boolean hasMinimumBalance(double minimumBalance) {

        boolean res = false;

        if (balance >= minimumBalance) {
            res = true;
        }

        return res;
    }

    // Method 1: Deposit Amount
    boolean deposit(double amount) {

        if (amount > 0) {
            balance = balance + amount;
            return true;
        }

        return false;
    }

    // Method 2: Withdraw Amount
    boolean withdraw(double amount) {

        if (amount > 0 && balance >= amount) {
            balance = balance - amount;
            return true;
        }

        return false;
    }

    // Method 3: Check Balance
    double checkBalance() {

        return balance;
    }

    // Main Method
    public static void main(String[] args) {

        Bank myBank = new Bank(
                "State Bank",
                101,
                "John Doe",
                123456789L,
                "Savings",
                1000
        );

        // Display Bank Details
        myBank.displayBankDetails();

        System.out.println();

        // Display User Details
        myBank.displayUserDetails();

        System.out.println();

        // Display Account Details
        myBank.displayAccountDetails();

        System.out.println();

        // Account Summary
        System.out.println("----- Account Summary -----");
        System.out.println(myBank.createAccountSummary());

        System.out.println();

        // Minimum Balance Check
        System.out.println(
                "Has Minimum Balance ($500): "
                + myBank.hasMinimumBalance(500)
        );

        System.out.println();

        // Deposit
        boolean depositResult = myBank.deposit(500);

        System.out.println(
                "Deposit Successful: " + depositResult
        );

        System.out.println(
                "Balance After Deposit: "
                + myBank.checkBalance()
        );

        System.out.println();

        // Withdraw
        boolean withdrawResult = myBank.withdraw(300);

        System.out.println(
                "Withdrawal Successful: " + withdrawResult
        );

        System.out.println(
                "Balance After Withdrawal: "
                + myBank.checkBalance()
        );

        System.out.println();

        // Final Balance
        System.out.println(
                "Final Balance: " + myBank.checkBalance()
        );
    }
}
