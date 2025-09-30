//The basicVehicle Abstract Class 
abstract public  class basicVehicle  implements vehicle{
private int noOfWheels;
private int noOfSeats;
private int noOfDoors;
private String type;
//--------------------------------------
//getter
    public int getNoOfWheels() {
        return noOfWheels;
    }

    public int getNoOfSeats() {
        return noOfSeats;
    }

    public int getNoOfDoors() {
        return noOfDoors;
    }

    public String getType() {
        return type;
    }
    
//---------------------------------------
// setters
    public void setNoOfWheels(int noOfWheels) {
        this.noOfWheels = noOfWheels;
    }

    public void setNoOfSeats(int noOfSeats) {
        this.noOfSeats = noOfSeats;
    }

    public void setNoOfDoors(int noOfDoors) {
        this.noOfDoors = noOfDoors;
    }

    public void setType(String type) {
        this.type = type;
    }
//------------------------------------------- 
//constructor
public basicVehicle(int noOfWheels, int noOfSeats, int noOfDoors, String type) {
        this.noOfWheels = noOfWheels;
        this.noOfSeats = noOfSeats;
        this.noOfDoors = noOfDoors;
        this.type = type;
    }
//------------------------------------------------------------------------------
//to string
    @Override
    public String toString() {
        return  "Type:" +type
                +"\n#Of Wheels:"+noOfWheels
                +"\n#of Seats:"+noOfSeats
                +"\n#of Doors:"+noOfDoors;
    }
//-------------------------------------------------------------------------------------------------------------
    @Override
    public int getNumberOfSeats() {
    return noOfSeats;
     }

    @Override
    public int getNumberOfWheels() {
    return noOfWheels;
     }

    @Override
    public String getVehicleType() {
    return type;
     }
 public int getnoOfDoors(){      
        
        return noOfDoors;
 
    }
}//basicVehicle ends here
