
package banking;


import banking.exceptions.InsufficientFundsException;
import banking.exceptions.InvalidAmountException;
import banking.exceptions.InvalidPinException;

public class ATM {
        private banking.Bank bank;
        private int currentAccountNumber;
        private boolean loggedIn;

        public ATM(banking.Bank bank) {
            this.bank = bank;
            this.loggedIn = false;
        }

        public void insertCard(int accountNumber, String pin) throws InvalidPinException {
            Account account = bank.findAccount(accountNumber);
            if (account == null) throw new IllegalArgumentException("Account not found.");
            account.checkBalance(pin);
            this.currentAccountNumber = accountNumber;
            this.loggedIn = true;
        }

        public void ejectCard() {
            this.loggedIn = false;
            this.currentAccountNumber = 0;
        }

        public int checkBalance(String pin) throws InvalidPinException {
            ensureLoggedIn();
            return bank.checkBalance(currentAccountNumber, pin);
        }

        public void deposit(int amount) throws InvalidAmountException {
            ensureLoggedIn();
            bank.deposit(currentAccountNumber, amount);
        }

        public void withdraw(int amount, String pin)
                throws InvalidAmountException, InsufficientFundsException, InvalidPinException {
            ensureLoggedIn();
            bank.withdraw(currentAccountNumber, amount, pin);
        }

        public boolean isLoggedIn() { return loggedIn; }

        private void ensureLoggedIn() {
            if (!loggedIn) throw new IllegalStateException("No card inserted. Please insert your card first.");
        }
    }


