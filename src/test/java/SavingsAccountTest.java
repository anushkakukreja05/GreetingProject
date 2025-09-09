import org.example.SavingsAccount;
import org.junit.jupiter.api.Assertions;
//import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SavingsAccountTest {
    @Test
    public void testWithdraw() {
        System.out.println("testing Withdraw");
        double openingBalance = 4000;
        double amountToWithdraw = 2000;
        SavingsAccount acc2 = new SavingsAccount();
        Assertions.assertTrue(acc2 != null);
        System.out.println("Object creation test case passed");
        acc2.deposit(openingBalance);

        acc2.withdraw(amountToWithdraw);
        double expectedBalance = openingBalance - amountToWithdraw;
        acc2.getBalance();
        acc2.getBalance();
        Assertions.assertEquals(expectedBalance,acc2.getBalance());
        System.out.println("Withdraw test case passed");
    }
}
