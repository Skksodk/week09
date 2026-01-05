package workshop;


/**
 * Write a description of class employee here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class employee
{
    int employeeId;
    String name;
    double basicSalary;
    
    public employee(int employeeId ,String name,double basicSalary)
    {
        this.employeeId=  employeeId;
        this.name = name;
        this. basicSalary = basicSalary;
        
    }
     
    double calculateBonus()
    {
        return basicSalary+0.10*basicSalary;
    }
    
    void displayEmployee()
    {
        System.out.println(" Id = " +employeeId);
        System.out.println(" Name = " +name);
        System.out.println(" Salary = " +basicSalary);
    }
}

class ParmanentEmployee extends employee
{
    double HRA;
    double DA;
    
    public ParmanentEmployee(int employeeId ,String name,double basicSalary,double HRA , double DA)
    {
        super(employeeId ,name, basicSalary);
        this.HRA = HRA ;
        this.DA = DA;
        
    }
    
    double calculateTotalSalary()
    {
        return basicSalary + HRA + DA + 0.10*basicSalary;
    }
}

class contractEmployee extends employee
{
    int workingDays;
    
    public contractEmployee(int employeeId ,String name,double basicSalary,int workingDays)
    {
        super(employeeId ,name, basicSalary);
        this.workingDays = workingDays ;
        
    }
    
    double calculateTotalSalary()
    {
        return basicSalary * workingDays ;
    }
}