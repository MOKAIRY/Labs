
//import java.util.*;
//import java.io.*;

public class TestApplicationClass {

    public static void main(String[] args) {
        //Create an object of the class Car and the class Bus
        //through polymorphic referencing and display their contents.
        basicVehicle mycar=new Car(4,5,2,"Car");
        //or
        //Car mYcar = new Car(5, 4, 3, "a");
        basicVehicle myBus=new Bus(35,6,4,"Bus","BoB Smith");
        //or
        //Bus mybus=new Bus(35,6,4,"Bus","BoB Smith");
        //---------------------------------------------------
        System.out.println(mycar.toString());
        System.out.println(myBus.toString());
           
 
    }

}
