package banking;

import banking.exceptions.InsufficientFundsException;
import banking.exceptions.InvalidAmountException;
import banking.exceptions.InvalidPinException;

public class Account {
    private String name;
    private int balance;
    private String pin;
    private int number;

    public Account(String name, int number, String pin) {
        this.name = name;
        this.number = number;
        this.pin = pin;
        this.balance = 0;
    }

    public void deposit(int amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Deposit amount must be positive.");
        }
        balance += amount;
    }

    public void withdraw(int amount, String pin) throws InvalidAmountException, InsufficientFundsException, InvalidPinException {
        if (!this.pin.equals(pin)) {
            throw new InvalidPinException("Incorrect PIN.");
        }
        if (amount <= 0) {
            throw new InvalidAmountException("Withdrawal amount must be positive.");
        }
        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient funds.");
        }
        balance -= amount;
    }

    public int checkBalance(String pin) throws InvalidPinException {
        if (!this.pin.equals(pin)) {
            throw new InvalidPinException("Incorrect PIN.");
        }
        return balance;
    }

    public int getNumber() { return number; }
    public String getName()  { return name; }
}


