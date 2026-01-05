package workshop;


/**
 * Write a description of class vehicle here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class vehicle
{
    int vehicleId;
    String brand;
    double basePrice;
    
    public vehicle(int vehicleId , String brand , double basePrice)
    {
        this.vehicleId = vehicleId;
        this.brand = brand ;
        this. basePrice = basePrice;
        
    }
    
    void displayVehicleInfo()
    {
        System.out.println(" Vehicle Id = " +vehicleId);
        System.out.println(" Brand = " +brand);
        System.out.println(" Base price = " +basePrice);
    }
    
    double calculateTax()
    {
        return 0.10*basePrice;
    }
    
    public static void main(String[] args)
{
    car v1 = new car (172 , "Ferrari" ,87444.66 , 2 , "petrol");
    v1.displayVehicleInfo();
    System.out.println("Tax = " +v1.calculateTax());
    System.out.println(v1.calculateFinalPrice());
    
    System.out.println("");
    bike b1 = new bike (6732 , "Ducati" , 74443.88 , 998);
    b1.displayVehicleInfo();
    System.out.println("Tax = " +b1.calculateTax());
    System.out.println("FInal price " +b1.calculateFinalPrice());
}

}

