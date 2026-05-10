package banking;

import exceptions.InvalidAmountException;
import exceptions.InsufficientFundsException;
import exceptions.InvalidPinException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BankTest {

    private Bank bank;
    private Account alice;
    private Account bob;

    @BeforeEach
    void setUp() throws Exception {
        bank  = new Bank("MyBank");
        alice = bank.registerCustomer("Alice", "1234");
        bob   = bank.registerCustomer("Bob",   "5678");
        bank.deposit(alice.getNumber(), 1000);
        bank.deposit(bob.getNumber(),   500);
    }



    @Test
    void registerCustomer_returnsAccountWithUniqueNumber() {
        assertNotEquals(alice.getNumber(), bob.getNumber());
    }


    @Test
    void findAccount_existingNumber_returnsAccount() {
        assertNotNull(bank.findAccount(alice.getNumber()));
    }

    @Test
    void findAccount_unknownNumber_returnsNull() {
        assertNull(bank.findAccount(9999));
    }


    @Test
    void deposit_validAmount_updatesBalance() throws Exception {
        bank.deposit(alice.getNumber(), 200);
        assertEquals(1200, bank.checkBalance(alice.getNumber(), "1234"));
    }

    @Test
    void deposit_invalidAmount_throwsInvalidAmountException() {
        assertThrows(InvalidAmountException.class,
                () -> bank.deposit(alice.getNumber(), -50));
    }


    @Test
    void withdraw_validWithdrawal_updatesBalance() throws Exception {
        bank.withdraw(alice.getNumber(), 300, "1234");
        assertEquals(700, bank.checkBalance(alice.getNumber(), "1234"));
    }

    @Test
    void withdraw_wrongPin_throwsInvalidPinException() {
        assertThrows(InvalidPinException.class,
                () -> bank.withdraw(alice.getNumber(), 100, "wrong"));
    }

    @Test
    void withdraw_insufficientFunds_throwsInsufficientFundsException() {
        assertThrows(InsufficientFundsException.class,
                () -> bank.withdraw(alice.getNumber(), 9999, "1234"));
    }


    @Test
    void transfer_validTransfer_movesFunds() throws Exception {
        bank.transfer(alice.getNumber(), bob.getNumber(), 400, "1234");
        assertEquals(600, bank.checkBalance(alice.getNumber(), "1234"));
        assertEquals(900, bank.checkBalance(bob.getNumber(),   "5678"));
    }

    @Test
    void transfer_insufficientFunds_throwsInsufficientFundsException() {
        assertThrows(InsufficientFundsException.class,
                () -> bank.transfer(alice.getNumber(), bob.getNumber(), 5000, "1234"));
    }


    @Test
    void checkBalance_correctPin_returnsBalance() throws Exception {
        assertEquals(1000, bank.checkBalance(alice.getNumber(), "1234"));
    }


    @Test
    void removeAccount_correctPin_removesAccount() throws Exception {
        bank.removeAccount(alice.getNumber(), "1234");
        assertNull(bank.findAccount(alice.getNumber()));
    }

    @Test
    void removeAccount_wrongPin_throwsInvalidPinException() {
        assertThrows(InvalidPinException.class,
                () -> bank.removeAccount(alice.getNumber(), "wrong"));
    }
}
