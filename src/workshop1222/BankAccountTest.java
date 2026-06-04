package workshop1222;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class BankAccountTest {

    @Test
    public void testDepositAndWithdraw() {
        BankAccount account = new BankAccount();

        // Deposit 100
        account.deposit(100.0);
        assertEquals(100.0, account.getBalance(), 0.001);

        // Withdraw 50
        boolean withdrawSuccess = account.withdraw(50.0);
        assertTrue(withdrawSuccess);
        assertEquals(50.0, account.getBalance(), 0.001);

        // Attempt to withdraw 60 (should fail)
        boolean withdrawFail = account.withdraw(60.0);
        assertFalse(withdrawFail);
        assertEquals(50.0, account.getBalance(), 0.001);
        
    }
}

