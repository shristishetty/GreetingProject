import org.example.SavingsAccount;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SavingAccountsTest {

    @Test
    public void testWithdraw(){
        System.out.println("Testing Withdraw");
        double openingBalance = 4000;
        double amountToWithdraw = 2000;
        SavingsAccount savAcc = new SavingsAccount(openingBalance);
        Assertions.assertNotNull(savAcc);
        System.out.println("Object creation test case passed...");
        savAcc.withdraw(amountToWithdraw);
        double expectedBalance = openingBalance-amountToWithdraw;

        Assertions.assertEquals(expectedBalance,savAcc.getBalance());

        System.out.println("Tested Withdraw");
    }
}
