import java.util.ArrayList;

public class Bank {

    private ArrayList<Account> accounts;
    private ArrayList<Transaction> transactions;

    // Constructor
    public Bank() {

        accounts = new ArrayList<>();
        transactions = new ArrayList<>();

        // Sample Accounts
        accounts.add(new Account("user01", "1234", 10000));
        accounts.add(new Account("user02", "5678", 8000));
        accounts.add(new Account("user03", "1111", 5000));
    }

    // Login Method
    public Account login(String userId, String pin) {

        for (Account account : accounts) {

            if (account.getUserId().equals(userId)
                    && account.checkPin(pin)) {

                return account;
            }
        }

        return null;
    }

    // Find Account
    public Account findAccount(String userId) {

        for (Account account : accounts) {

            if (account.getUserId().equals(userId)) {

                return account;
            }
        }

        return null;
    }

    // Add Transaction
    public void addTransaction(Transaction transaction) {

        transactions.add(transaction);
    }

    // Show Transaction History
    public void showHistory() {

        if (transactions.isEmpty()) {

            System.out.println("\nNo Transactions Available.");

            return;
        }

        System.out.println("\n========== TRANSACTION HISTORY ==========");

        for (Transaction transaction : transactions) {

            System.out.println(transaction);
        }

        System.out.println("=========================================");
    }
}