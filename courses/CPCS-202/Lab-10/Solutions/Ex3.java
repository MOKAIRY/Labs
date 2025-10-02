/*
 * NAME: L...#
 */

package Lab10;

import java.util.Scanner;

public class Ex3 {
    
    public static boolean isValid( double side1, double side2, double side3) {
        
        if((side1 + side2 > side3) || (side1 + side3 > side2) || (side3 + side2 > side1))
            return true;
        else
            return false;
                    
    }
    
    public static double area( double side1, double side2, double side3) {
        
        double s = (side1 + side2 + side3) / 2.0;
        
        double area = Math.sqrt(s * (s - side1) * (s - side3) * (s - side3));
        
        return area;
    }


    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        
        double s1 = input.nextDouble();
        double s2 = input.nextDouble();
        double s3 = input.nextDouble();
        
        if(isValid(s1, s2, s3))
            System.out.println("The area is: " + area(s1, s2, s3));
        else
            System.out.println("The input is invalid.");
    }
    
}
