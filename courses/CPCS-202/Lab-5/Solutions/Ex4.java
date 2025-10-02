/*
 * NAME: L...#
 */
package lab5;

import java.util.Scanner;

public class Ex4 {

    public static void main(String[] args) {
    
        /* prompts the user to enter 
        0 to convert from U.S dollars to Saudi SAR
        1  to convert from Saudi SAR and U.S dollars
        */
        Scanner input = new Scanner(System.in);
        System.out.print("Enter 0 OR 1: ");
        int user = input.nextInt();
        
        switch (user)
        {
            case 0: 
                System.out.print("Enter the amount in U.S dollars: ");
                double amountInUS = input.nextDouble();
                System.out.println(amountInUS + " = " + amountInUS * 3.75);
                break;
            case 1: 
                System.out.print("Enter the amount in Saudi SAR: ");
                double amountInSAR = input.nextDouble();
                System.out.println(amountInSAR + " = " + amountInSAR / 3.75);
                break;
        }
    }
    
}
