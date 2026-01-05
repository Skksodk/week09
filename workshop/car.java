package workshop;


/**
 * Write a description of class car here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class car extends vehicle
{
    int numberOfDoors;
    String fuelType;
    
    car(int vehicleId,String brand , double basePrice,int numberOfDoors , String fuelType)
    {
        super(vehicleId, brand , basePrice);
        this.numberOfDoors = numberOfDoors;
        this.fuelType = fuelType;
        
    }
    
    double calculateFinalPrice()
    {
        return basePrice+0.10*basePrice+0.05*basePrice;
    }
}