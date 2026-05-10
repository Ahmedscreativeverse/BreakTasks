package banking;

import banking.exceptions.InsufficientFundsException;
import banking.exceptions.InvalidAmountException;
import banking.exceptions.InvalidPinException;

import java.util.ArrayList;
import java.util.List;

public class Bank {
    private String name;
    private List<Account> accounts;
    private int nextAccountNumber = 1001;

    public Bank(String name) {
        this.name = name;
        this.accounts = new ArrayList<>();
    }

    public Account registerCustomer(String customerName, String pin) {
        Account account = new Account(customerName, nextAccountNumber++, pin);
        accounts.add(account);
        return account;
    }

    public Account findAccount(int accountNumber) {
        for (Account acc : accounts) {
            if (acc.getNumber() == accountNumber) return acc;
        }
        return null;
    }

    public void removeAccount(int accountNumber, String pin) throws InvalidPinException {
        Account account = findAccount(accountNumber);
        if (account == null) throw new IllegalArgumentException("Account not found.");
        account.checkBalance(pin); // validates PIN
        accounts.remove(account);
    }

    public void deposit(int accountNumber, int amount) throws InvalidAmountException {
        Account account = findAccount(accountNumber);
        if (account == null) throw new IllegalArgumentException("Account not found.");
        account.deposit(amount);
    }

    public void withdraw(int accountNumber, int amount, String pin)
            throws InvalidAmountException, InsufficientFundsException, InvalidPinException {
        Account account = findAccount(accountNumber);
        if (account == null) throw new IllegalArgumentException("Account not found.");
        account.withdraw(amount, pin);
    }

    public void transfer(int fromNumber, int toNumber, int amount, String pin)
            throws InvalidAmountException, InsufficientFundsException, InvalidPinException {
        Account from = findAccount(fromNumber);
        Account to   = findAccount(toNumber);
        if (from == null || to == null) throw new IllegalArgumentException("Account not found.");
        from.withdraw(amount, pin);
        to.deposit(amount);
    }

    public int checkBalance(int accountNumber, String pin) throws InvalidPinException {
        Account account = findAccount(accountNumber);
        if (account == null) throw new IllegalArgumentException("Account not found.");
        return account.checkBalance(pin);
    }

    public String getName() { return name; }
}
