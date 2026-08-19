
import java.util.Scanner;

public class BankApplication {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            // Receive user's details
            System.out.print("Enter Bank Name: ");
            String bankName = sc.nextLine();

            System.out.print("Enter User ID: ");
            int userId = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter User Name: ");
            String userName = sc.nextLine();

            System.out.print("Enter Account Number: ");
            long accountNumber = sc.nextLong();

            sc.nextLine();

            System.out.print("Enter Account Type: ");
            String accountType = sc.nextLine();

            System.out.print("Enter Opening Balance: ");
            double balance = sc.nextDouble();

            // Create only ONE Bank object
            Bank myBank = new Bank(
                    bankName,
                    userId,
                    userName,
                    accountNumber,
                    accountType,
                    balance
            );

            int choice;

            // Loop until user selects 0
            do {

                System.out.println();
                System.out.println("===== BANK MENU =====");
                System.out.println("1. Display Complete Details");
                System.out.println("2. Deposit Amount");
                System.out.println("3. Withdraw Amount");
                System.out.println("4. Check Balance");
                System.out.println("5. Display Account Summary");
                System.out.println("6. Check Minimum Balance");
                System.out.println("0. Exit");
                System.out.print("Enter your choice: ");

                choice = sc.nextInt();

                switch (choice) {

                    case 1 -> {
                        myBank.displayBankDetails();
                        myBank.displayUserDetails();
                        myBank.displayAccountDetails();
                    }

                    case 2 -> {
                        System.out.print("Enter deposit amount: ");
                        double depositAmount = sc.nextDouble();

                        boolean depositResult
                                = myBank.deposit(depositAmount);

                        if (depositResult) {

                            System.out.println(
                                    "Deposit successful."
                            );

                            double updatedBalance
                                    = myBank.checkBalance();

                            System.out.println(
                                    "Updated Balance: "
                                    + updatedBalance
                            );

                        } else {

                            System.out.println(
                                    "Deposit failed. Amount must be greater than zero."
                            );
                        }
                    }

                    case 3 -> {
                        System.out.print("Enter withdrawal amount: ");
                        double withdrawAmount = sc.nextDouble();

                        boolean withdrawResult
                                = myBank.withdraw(withdrawAmount);

                        if (withdrawResult) {

                            System.out.println(
                                    "Withdrawal successful."
                            );

                            double updatedBalance
                                    = myBank.checkBalance();

                            System.out.println(
                                    "Updated Balance: "
                                    + updatedBalance
                            );

                        } else {

                            System.out.println(
                                    "Withdrawal failed. Invalid amount or insufficient balance."
                            );
                        }
                    }

                    case 4 -> {
                        double currentBalance
                                = myBank.checkBalance();

                        System.out.println(
                                "Current Balance: "
                                + currentBalance
                        );
                    }

                    case 5 -> {
                        String summary
                                = myBank.createAccountSummary();

                        System.out.println();
                        System.out.println(
                                "----- Account Summary -----"
                        );

                        System.out.println(summary);
                    }

                    case 6 -> {
                        System.out.print(
                                "Enter minimum balance amount: "
                        );

                        double minimumBalance
                                = sc.nextDouble();

                        boolean minimumResult
                                = myBank.hasMinimumBalance(
                                        minimumBalance
                                );

                        if (minimumResult) {

                            System.out.println(
                                    "Minimum balance is maintained."
                            );

                        } else {

                            System.out.println(
                                    "Minimum balance is not maintained."
                            );
                        }
                    }

                    case 0 ->
                        System.out.println(
                                "Thank you for using the Bank Application."
                        );

                    default ->
                        System.out.println(
                                "Invalid choice. Please select a valid option."
                        );
                }

            } while (choice != 0);
        }
    }
}
