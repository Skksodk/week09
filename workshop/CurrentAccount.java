package workshop;


/**
 * Write a description of class c here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
class CurrentAccount extends bankAccount
 {
    private double overdraftLimit;

    public CurrentAccount(String accountNumber, String accountHolderName, double balance, double overdraftLimit)
    {
        super(accountNumber, accountHolderName, balance);
        this.overdraftLimit = overdraftLimit;
    }

    public boolean withdraw(double amount)
    {
        if (amount <= balance + overdraftLimit) 
        {
            balance = balance - amount;
            System.out.println("Withdrawn amount: " + amount);
            return true;
        } 
        else {
            System.out.println("Withdrawal unsuccessful!! ");
            return false;
        }
    }
}
