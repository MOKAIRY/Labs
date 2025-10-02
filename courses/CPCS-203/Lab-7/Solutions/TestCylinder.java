
import java.util.*;
public class TestCylinder {
public static void main(String[] args) {
    Scanner ABDO = new Scanner (System.in);
    System.out.println("***Cylinder***");
    System.out.println("--------------");
    System.out.println("Please, enter the cylinder's base radius: ");
    double radius=ABDO.nextDouble();
    System.out.println("--------------");
    System.out.println("Please, enter the cylinder's height: ");
    double hight=ABDO.nextDouble();
    System.out.println("--------------");
    System.out.println("Cylinder information:");
    Cylinder obj=new Cylinder(radius,hight);
    System.out.println(obj.toString());

    }//main ends here

}