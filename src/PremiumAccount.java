// PremiumAccount is a concrete implementation of the IAccount interface.
// It represents a bank account with NO credit limit.
// The account is allowed to go into unlimited debt (no lower bound on balance).
public class PremiumAccount implements IAccount {

    // Unique identifier for the account
    private int accountNumber;

    // Current balance of the account
    // This balance is allowed to go negative without any limit
    private double balance;

    // Constructor
    // Initializes the account with:
    // - an account number
    // - an initial balance of 0
    public PremiumAccount(int accountNumber) {
        this.accountNumber = accountNumber;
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

    // Withdraws money from the account.
    // Since this is a PremiumAccount, there is NO credit limit.
    // The full requested amount is always withdrawn.
    // The method returns the amount that was withdrawn.
    @Override
    public double Withdraw(double amount) {
        if (amount <= 0) {
            return 0;
        }

        balance -= amount;
        return amount;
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
