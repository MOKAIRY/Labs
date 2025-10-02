/*
 * NAME: L...#
 */
package lab3;

import java.util.Scanner;

public class Ex3 {

    
    public static void main(String[] args) {
        
        // Scanner input
        Scanner input = new Scanner(System.in);
        
        // Ask the user to enter the driving distance
        System.out.print("Enter the driving distance: ");
        double distance = input.nextDouble();
        
        // Ask the user to enter miles per gallon
        System.out.print("Enter miles per gallon: ");
        double miles = input.nextDouble();
        
        // Ask the user to enter price per gallon
        System.out.print("Enter price per gallon: ");
        double price = input.nextDouble();
        
        // Compute the cost of driving
        double cost = (distance / miles) * price;
        
        // Display the results
        System.out.println("The cost of driving is $"
                + (int)(cost * 100) / 100.0);
    }
    
}
