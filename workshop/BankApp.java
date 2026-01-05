package workshop;


/**
 * Write a description of class bb here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BankApp {
    public static void main(String[] args) 
    {
        SavingsAccount sa1 = new SavingsAccount( "SA10123", "Ram lal ", 20000, 5);

        sa1.deposit(50000);
        System.out.println("Savings Balance: " + sa1.getBalance());
        System.out.println("Interest: " + sa1.calculateInterest());

        System.out.println("------  ------  ---------  --------");

        CurrentAccount ca1 = new CurrentAccount("CA20871", "sneehhaa ", 50030, 3000);

        ca1.deposit(1000);
        ca1.withdraw(7000);
        System.out.println("Current Balance: " + ca1.getBalance());
    }
}
