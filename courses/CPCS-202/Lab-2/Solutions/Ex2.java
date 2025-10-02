/*
 * NAME: L...#
*/
package lab2;

import java.util.Scanner;

public class Ex2 {

    public static void main(String[] args) {
        // Ask the user to enter 
        Scanner input = new Scanner(System.in);
        // Enter the subtotal
        System.out.print("Enter the subtotal: ");
        double subtotal = input.nextDouble();
        // Enter the tip rate
        System.out.print("Enter the tip rate: ");
        double tipRate = input.nextDouble();
        
        // compute the tip rate and subtotal after tip
        double newTip = (tipRate / 100) * subtotal;
        double newSubtotal = subtotal + ( (tipRate / 100) * subtotal );
       
        
        // Display the results 
        System.out.println("The tip is " + (float)newTip + " and the total is " 
                + newSubtotal + "sr.");
    }
    
}
