// BasicAccount is a concrete implementation of the IAccount interface.
// It represents a simple bank account with:
// - NO overdraft (cannot go below 0)
// - A limit on how much can be withdrawn in a single operation
public class BasicAccount implements IAccount {

    // Unique identifier for the account
    private int accountNumber;

    // Current balance of the account
    private double balance;

    // Maximum amount that can be withdrawn in a single Withdraw call
    private double withdrawLimit;

    // Constructor
    // Initializes the account with:
    // - an account number
    // - a withdraw limit
    // - an initial balance of 0
    public BasicAccount(int accountNumber, double withdrawLimit) {
        this.accountNumber = accountNumber;
        this.withdrawLimit = withdrawLimit;
        this.balance = 0;
    }

    // Deposits money into the account.
    // This method modifies the internal balance.
    // It does NOT return anything because the operation is assumed to always succeed.
    @Override
    public void Deposit(double amount) {
        if (amount <= 0) {
            return; //If its 0 or less, it will ignore it (invalid deposit)
        }
        balance += amount;
    }

    // Attempts to withdraw money from the account.
    // The actual withdrawn amount may be smaller than the requested amount due to:
    // - the withdraw limit
    // - the fact that the balance cannot go below 0
    // The method returns the amount that was actually withdrawn.
    @Override
    public double Withdraw(double amount) {
        if (amount <= 0) {
            return 0;
        }
        // Cannot withdraw more than the per-withdraw limit
        double requestedCapped = Math.min(amount, withdrawLimit);

        // BasicAccount cannot go below 0, so cannot withdraw more than current balance
        double actualWithdrawn = Math.min(requestedCapped, balance);

        balance -= actualWithdrawn;
        return actualWithdrawn;
    }

    // Returns the current balance of the account.
    // This does NOT modify any state.
    @Override
    public double GetCurrentBalance() {
        return balance;
    }

    // Returns the unique account number.
    // This does NOT modify any state.
    @Override
    public int GetAccountNumber() {
        return accountNumber;
    }
}

