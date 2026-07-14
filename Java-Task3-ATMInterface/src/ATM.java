import java.util.Scanner;

public class ATM {

    private Bank bank;
    private Scanner sc;

    public ATM(Bank bank) {
        this.bank = bank;
        sc = new Scanner(System.in);
    }

    public void start() {

        System.out.println("=================================");
        System.out.println("      WELCOME TO JAVA ATM");
        System.out.println("=================================");

        Account currentUser = login();

        if (currentUser == null) {
            System.out.println("\nToo many failed attempts.");
            return;
        }

        int choice;

        do {

            System.out.println("\n============== ATM MENU ==============");

            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Check Balance");
            System.out.println("6. Quit");

            System.out.print("\nEnter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 2:
                    withdraw(currentUser);
                    break;

                case 3:
                    deposit(currentUser);
                    break;

                case 5:
                    checkBalance(currentUser);
                    break;

                
                case 1:
                    bank.showHistory();
                    break;

                case 4:
                    transfer(currentUser);
                    break;

                case 6:
                    System.out.println("\nThank You For Using Java ATM!");
                    break;


                    

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);
    }

    // LOGIN
    private Account login() {

        for (int i = 1; i <= 3; i++) {

            System.out.print("\nEnter User ID : ");
            String id = sc.next();

            System.out.print("Enter PIN : ");
            String pin = sc.next();

            Account account = bank.login(id, pin);

            if (account != null) {

                System.out.println("\nLogin Successful!");

                return account;
            }

            System.out.println("Invalid User ID or PIN.");

            System.out.println("Attempts Left : " + (3 - i));
        }

        return null;
    }

    // CHECK BALANCE
    private void checkBalance(Account account) {

        System.out.println("\nCurrent Balance : ₹"
                + account.getBalance());

    }

    // DEPOSIT
    private void deposit(Account account) {

        System.out.print("\nEnter Amount to Deposit : ");

        double amount = sc.nextDouble();

        if (amount <= 0) {

            System.out.println("Invalid Amount.");

            return;
        }

        account.deposit(amount);

        bank.addTransaction(

                new Transaction(

                        "Deposit",

                        amount,

                        "Cash Deposit"

                )

        );

        System.out.println("Deposit Successful.");

        System.out.println("New Balance : ₹"

                + account.getBalance());

    }

    // WITHDRAW
    private void withdraw(Account account) {

        System.out.print("\nEnter Amount to Withdraw : ");

        double amount = sc.nextDouble();

        if (account.withdraw(amount)) {

            bank.addTransaction(

                    new Transaction(

                            "Withdraw",

                            amount,

                            "ATM Withdrawal"

                    )

            );

            System.out.println("Withdrawal Successful.");

            System.out.println("Remaining Balance : ₹"

                    + account.getBalance());

        } else {

            System.out.println("Insufficient Balance.");

        }


    }
    // TRANSFER
    private void transfer(Account sender) {

    System.out.print("\nEnter Receiver User ID : ");
    String receiverId = sc.next();

    Account receiver = bank.findAccount(receiverId);

    if (receiver == null) {

        System.out.println("Receiver Account Not Found.");

        return;
    }

    if (receiver == sender) {

        System.out.println("You cannot transfer to your own account.");

        return;
    }

    System.out.print("Enter Amount : ");

    double amount = sc.nextDouble();

    if (sender.transfer(receiver, amount)) {

        bank.addTransaction(

                new Transaction(

                        "Transfer",

                        amount,

                        "Transferred to " + receiverId

                )

        );

        System.out.println("Transfer Successful.");

        System.out.println("Remaining Balance : ₹"

                + sender.getBalance());

    } else {

        System.out.println("Transfer Failed.");

    }

}

}
