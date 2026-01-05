package workshop;


/**
 * Write a description of class bankAccount here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class bankAccount
{
    protected String accountNumber;
    protected String accountHolderName;
    protected double balance;

    public bankAccount(String accountNumber, String accountHolderName, double balance)
    {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    public void deposit(double amount)
    {
        if (amount > 0)
        {
            balance = balance + amount;
            System.out.println("Deposited: " + amount);
        }
    }

    public double getBalance()
    {
        return balance;
    }
}