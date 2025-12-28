import java.util.ArrayList;
import java.util.List;

// Bank is a concrete implementation of the IBank interface.
// It is responsible for managing accounts (opening, closing, and querying them).
// The Bank itself does NOT handle money directly; it delegates all financial
// operations to the accounts.
public class Bank implements IBank {

    // List that stores all accounts currently opened in the bank
    private List<IAccount> accounts;

    // Constructor
    // Initializes the bank with an empty list of accounts
    public Bank() {
        this.accounts = new ArrayList<>();
    }

    // Opens a new account in the bank.
    // The account is added to the internal list of accounts.
    @Override
    public void OpenAccount(IAccount account) {
        accounts.add(account);
    }

    // Attempts to close an account by account number.
    // An account can only be closed if its balance is NOT negative.
    // If the account is in debt, it is not removed.
    @Override
    public void CloseAccount(int accountNumber) {
        IAccount accountToRemove = null;

        // Search for the account with the given account number
        for (IAccount account : accounts) {
            if (account.GetAccountNumber() == accountNumber) {
                accountToRemove = account;
                break;
            }
        }

        // If account was not found, do nothing
        if (accountToRemove == null) {
            return;
        }

        // Check if the account is not in debt
        if (accountToRemove.GetCurrentBalance() >= 0) {
            accounts.remove(accountToRemove);
        } else {
            // Do nothing (the expected output does not include a print here)
        }
    }

    // Returns a list of all accounts currently in the bank.
    @Override
    public List<IAccount> GetAllAccounts() {
        return accounts;
    }

    // Returns a list of all accounts that are currently in debt
    // (i.e., balance is negative).
    @Override
    public List<IAccount> GetAllAccountsInDebt() {
        List<IAccount> result = new ArrayList<>();

        for (IAccount account : accounts) {
            if (account.GetCurrentBalance() < 0) {
                result.add(account);
            }
        }

        return result;
    }

    // Returns a list of all accounts with a balance greater than the given value.
    @Override
    public List<IAccount> GetAllAccountsWithBalance(double balanceAbove) {
        List<IAccount> result = new ArrayList<>();

        for (IAccount account : accounts) {
            if (account.GetCurrentBalance() > balanceAbove) {
                result.add(account);
            }
        }

        return result;
    }
}
