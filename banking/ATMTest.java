package banking;

import exceptions.InvalidAmountException;
import exceptions.InsufficientFundsException;
import exceptions.InvalidPinException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ATMTest {

    private Bank bank;
    private ATM  atm;
    private Account alice;

    @BeforeEach
    void setUp() throws Exception {
        bank  = new Bank("MyBank");
        alice = bank.registerCustomer("Alice", "1234");
        bank.deposit(alice.getNumber(), 1000);
        atm = new ATM(bank);
    }


    @Test
    void insertCard_correctPin_logsIn() throws Exception {
        atm.insertCard(alice.getNumber(), "1234");
        assertTrue(atm.isLoggedIn());
    }

    @Test
    void insertCard_wrongPin_throwsInvalidPinException() {
        assertThrows(InvalidPinException.class,
                () -> atm.insertCard(alice.getNumber(), "0000"));
        assertFalse(atm.isLoggedIn());
    }


    @Test
    void ejectCard_logsOut() throws Exception {
        atm.insertCard(alice.getNumber(), "1234");
        atm.ejectCard();
        assertFalse(atm.isLoggedIn());
    }


    @Test
    void checkBalance_loggedIn_returnsBalance() throws Exception {
        atm.insertCard(alice.getNumber(), "1234");
        assertEquals(1000, atm.checkBalance("1234"));
    }

    @Test
    void checkBalance_notLoggedIn_throwsIllegalStateException() {
        assertThrows(IllegalStateException.class,
                () -> atm.checkBalance("1234"));
    }


    @Test
    void deposit_loggedIn_updatesBalance() throws Exception {
        atm.insertCard(alice.getNumber(), "1234");
        atm.deposit(500);
        assertEquals(1500, atm.checkBalance("1234"));
    }

    @Test
    void deposit_negativeAmount_throwsInvalidAmountException() throws Exception {
        atm.insertCard(alice.getNumber(), "1234");
        assertThrows(InvalidAmountException.class, () -> atm.deposit(-100));
    }


    @Test
    void withdraw_validAmount_decreasesBalance() throws Exception {
        atm.insertCard(alice.getNumber(), "1234");
        atm.withdraw(200, "1234");
        assertEquals(800, atm.checkBalance("1234"));
    }

    @Test
    void withdraw_insufficientFunds_throwsInsufficientFundsException() throws Exception {
        atm.insertCard(alice.getNumber(), "1234");
        assertThrows(InsufficientFundsException.class,
                () -> atm.withdraw(9999, "1234"));
    }

    @Test
    void withdraw_notLoggedIn_throwsIllegalStateException() {
        assertThrows(IllegalStateException.class,
                () -> atm.withdraw(100, "1234"));
    }
}
