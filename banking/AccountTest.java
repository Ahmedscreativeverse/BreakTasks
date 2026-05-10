package banking;

import exceptions.InvalidAmountException;
import exceptions.InsufficientFundsException;
import exceptions.InvalidPinException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {

    private Account account;

    @BeforeEach
    void setUp() {
        account = new Account("Alice", 1001, "1234");
    }



    @Test
    void deposit_validAmount_increasesBalance() throws Exception {
        account.deposit(500);
        assertEquals(500, account.checkBalance("1234"));
    }

    @Test
    void deposit_zeroAmount_throwsInvalidAmountException() {
        assertThrows(InvalidAmountException.class, () -> account.deposit(0));
    }

    @Test
    void deposit_negativeAmount_throwsInvalidAmountException() {
        assertThrows(InvalidAmountException.class, () -> account.deposit(-100));
    }



    @Test
    void withdraw_validAmountAndPin_decreasesBalance() throws Exception {
        account.deposit(1000);
        account.withdraw(400, "1234");
        assertEquals(600, account.checkBalance("1234"));
    }

    @Test
    void withdraw_wrongPin_throwsInvalidPinException() throws Exception {
        account.deposit(500);
        assertThrows(InvalidPinException.class, () -> account.withdraw(100, "0000"));
    }

    @Test
    void withdraw_insufficientFunds_throwsInsufficientFundsException() throws Exception {
        account.deposit(100);
        assertThrows(InsufficientFundsException.class, () -> account.withdraw(500, "1234"));
    }

    @Test
    void withdraw_zeroAmount_throwsInvalidAmountException() throws Exception {
        account.deposit(200);
        assertThrows(InvalidAmountException.class, () -> account.withdraw(0, "1234"));
    }



    @Test
    void checkBalance_correctPin_returnsBalance() throws Exception {
        account.deposit(300);
        assertEquals(300, account.checkBalance("1234"));
    }

    @Test
    void checkBalance_wrongPin_throwsInvalidPinException() {
        assertThrows(InvalidPinException.class, () -> account.checkBalance("9999"));
    }
}
