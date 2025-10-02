/*
 * NAME: L...#
 */

package lab3;

import java.util.Scanner;

public class Ex2 {

    
    public static void main(String[] args) {
         
        // Ask the user to enter integer number between 0 and 1000
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number between 0 and 1000: ");
        int number = input.nextInt();
        
        // get the digit one by one
        int digit1 = number % 10;
        number = number / 10;
        
        int digit2 = number % 10;
        number = number / 10;
        
        int digit3 = number % 10;
        
        // The sum of the digits
        int sum = digit1 + digit2 + digit3;
                
        // Displey the results
        System.out.println("The sum of the digits is " + sum);
    }
    
}
