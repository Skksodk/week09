package workshop;


/**
 * Write a description of class payroll here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class payroll
{
    public static void main (String[] args)
    {
        ParmanentEmployee e1 = new ParmanentEmployee (123,"Sandy",556677.89,9800.00,14000.56);
        
        e1.displayEmployee();
        System.out.println("The total salary = " + e1.calculateTotalSalary());
        
        contractEmployee c1 = new contractEmployee (199 , "Bikash",2000,30);
        
        c1.displayEmployee();
        System.out.println("The total salary = " + c1.calculateTotalSalary());
        
    }
}