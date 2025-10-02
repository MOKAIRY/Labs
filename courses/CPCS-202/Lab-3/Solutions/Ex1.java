/*
 * NAME: L...#
 */
 
package lab3;

import java.util.Scanner;

public class Ex1 {

    
    public static void main(String[] args) {
        
        // Scanner input
        Scanner input = new Scanner(System.in);
        
        // Ask the user to enter speed(v) and acceleration(a)
        System.out.print("Enter speed and accelerarion: ");
        double v = input.nextDouble();
        double a = input.nextDouble();
        
        // Compute the length
        double length = (Math.pow(v, 2)) / (2 * a);
        
        // take 3 digit after the number of length
        length = (int)(length * 1000) / 1000.0;
        
        // Display the result
        System.out.println("The minimum runway length for this airplan is " 
                + length);
        
        
    }
    
}
