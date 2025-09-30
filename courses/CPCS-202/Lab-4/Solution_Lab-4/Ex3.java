/*
 * NAME: L...#
 */
package lab4;

import java.util.Scanner;

public class Ex3 {

    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        // Get from the user a,b and c
        System.out.print("Enter a, b, c: ");
        double a = input.nextDouble();
        double b = input.nextDouble();
        double c = input.nextDouble();
        
        // Get the discriminant of the quadratic equation
        double discriminant = b * b - 4 * a * c;
        
        
        // Get the quadratic equations
        double r1 = (-b + Math.pow(discriminant, 0.5)) / (2 * a);
        double r2 = (-b - Math.pow(discriminant, 0.5)) / (2 * a);
        
        // If the discriminant positive
        if (discriminant > 0){
            System.out.println("The equation has two roots " 
                    + (int)(r1 * 1000000) / 1000000.0 + " and "
                    + (int)(r2 * 100000) / 100000.0);
        }
        
        // If the discriminant 0
        else if (discriminant == 0){
            System.out.println("The equation has one roots " + (int)r1);
        }
            
        // If the discriminant otherwise (negative)
        else {
            System.out.println("The equation has no real roots");
        }
    }
    
}
