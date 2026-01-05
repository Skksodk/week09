package workshop;


/**
 * Write a description of class staff here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class staff extends Person
{
    int workingHours;
    double ratePerHour;

    public staff(int id, String name, int workingHours, double ratePerHour) 
    {
        super(id, name , 0 ); 
        this.workingHours = workingHours;
        this.ratePerHour = ratePerHour;
    }

    public double calculateSalary() 
    {
        return workingHours * ratePerHour;
    }
}