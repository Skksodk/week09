package workshop;


/**
 * Write a description of class schoolApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class schoolApp
{
    public static void main(String[] args) {

        Teacher t1 = new Teacher(  1, "Hari", 34830, "Math", 10000 );
        System.out.println("Teacher Annual Salary: " + t1.calculateAnnualSalary());

        staff s = new staff(2, "Gita", 160, 250);
        System.out.println("Staff Salary: " + s.calculateSalary());
        
        System.out.println("College Name: " + Person.collegeName);
    }
}