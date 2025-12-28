// StandardAccount is a concrete implementation of the IAccount interface.
// It represents a bank account with a credit limit (overdraft allowed).
// The account balance is allowed to go down to the specified credit limit (negative value).
public class StandardAccount implements IAccount {

    // Unique identifier for the account
    private int accountNumber;

    // Current balance of the account
    private double balance;

    // Credit limit of the account (should be zero or negative)
    // Example: -100 means the balance cannot go below -100
    private double creditLimit;

    // Constructor
    // Initializes the account with:
    // - an account number
    // - a credit limit (expected to be zero or negative)
    // - an initial balance of 0
    public StandardAccount(int accountNumber, double creditLimit) {
        this.accountNumber = accountNumber;
        this.creditLimit = creditLimit;
        this.balance = 0;
    }

    // Deposits money into the account.
    // This method increases the balance by the given amount.
    // The operation is assumed to always succeed.
    @Override
    public void Deposit(double amount) {
        if (amount <= 0) {
            return; // ignore invalid deposits
        }
        balance += amount;
    }

    // Attempts to withdraw money from the account.
    // The account is allowed to go into debt up to the credit limit.
    // The withdrawn amount cannot cause the balance to go below the credit limit.
    // The method returns the amount that was actually withdrawn.
    @Override
    public double Withdraw(double amount) {
        if (amount <= 0) {
            return 0;
        }

        // Maximum amount that can be withdrawn without exceeding the credit limit
        double maxWithdrawable = balance - creditLimit;

        // The actual withdrawn amount is limited by the requested amount
        // and the maximum allowed withdrawal
        double actualWithdrawn = Math.min(amount, maxWithdrawable);

        balance -= actualWithdrawn;
        return actualWithdrawn;
    }

    // Returns the current balance of the account.
    // This method does not modify any state.
    @Override
    public double GetCurrentBalance() {
        return balance;
    }

    // Returns the unique account number.
    // This method does not modify any state.
    @Override
    public int GetAccountNumber() {
        return accountNumber;
    }
}
