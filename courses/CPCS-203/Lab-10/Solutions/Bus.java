//The Bus Class
public class Bus extends basicVehicle {//The Bus class extends the basicVehicle class.
//The Bus class has an instance variable, which is: driverName    
private String driverName;    
//
    public Bus(int noOfWheels, int noOfSeats, int noOfDoors, String type,String driverName) {
        super(noOfWheels, noOfSeats, noOfDoors, type);
     this.driverName=driverName;   
    }
//getters

    public String getDriverName() {
        return driverName;
    }
//setters

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }
//------------------------------------------------------------------------------
//The Bus class overrides the toString method to create a string representation of its objects.

    @Override
    public String toString() {
        return    super.toString()
                +"\nDriver : " + driverName    ;
    } 

    
}
