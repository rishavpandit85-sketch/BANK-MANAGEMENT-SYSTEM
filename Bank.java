
public class Bank {

    String bankName;
    int userId;
    String userName;
    long accountNumber;
    String accountType;
    double balance;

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

    void displayBankDetails() {
        System.out.println("Bank Name : " + bankName);
    }

    void displayUserDetails() {
        System.out.println("User Id : " + userId);
        System.out.println("User Name : " + userName);
    }

    void displayAccountDetails() { // Display the account number, account type, and current balance.
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account type : " + accountType);
        System.out.println("Current Balance : " + balance);
    }

    String createAccountSummary() {
        // bank name, user name, account number, account type, and balance.
        return "Bank Name : " + bankName
                + "\nUser name : " + userName
                + "\nAccount number : " + accountNumber
                + "\nAccount type : " + accountType
                + "\nBalance : " + balance;
    }

    boolean hasMinimumBalance(double minimumBalance) {
        boolean res = false;
        if (balance >= minimumBalance) {
            res = true;
        }
        return res;
    }

    public static void main(String[] args) {
        Bank myBank = new Bank("State Bank", 101, "John Doe", 1234567890L, "Savings", 1500.00);

        myBank.displayBankDetails();
        System.out.println();
        myBank.displayUserDetails();
        System.out.println();
        myBank.displayAccountDetails();
        System.out.println();
        System.out.println("--- Account Summary ---");
        System.out.println(myBank.createAccountSummary());
        System.out.println();
        System.out.println("Has Minimum Balance ($500): " + myBank.hasMinimumBalance(500.00));
    }
}
