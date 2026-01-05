package workshop;


/**
 * Write a description of class bike here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class bike extends vehicle
{
    int engineCapacity;
    
    bike(int vehicleId,String brand , double basePrice,int engineCapacity)
    {
        super(vehicleId, brand , basePrice);
        this.engineCapacity = engineCapacity ;
        
    }
    
    double calculateFinalPrice()
    {
        return basePrice+0.10*basePrice;
    }
}