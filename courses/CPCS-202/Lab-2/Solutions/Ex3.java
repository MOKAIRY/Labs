package Lab2;

/*
 * NAME: L...#
 */

import java.util.Scanner;

public class Ex3 {   
    
    public static void main(String[] args) {
        
        // Ask the user to enter the number of minutes
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of mintues: ");
        long mintues = input.nextLong();
        
        // Convert the number of mintues to the number of years and days
        long hours = mintues / 60;
        long days = hours / 24;
        long years = days / 365;
        long mintues2 = mintues - (years *(365 * 24 * (60)));
        
        long remDays = mintues2 / ( 60 * 24 );
        
        // Display the results
        System.out.println(mintues + " mintues is approximately " + years +
                " years and " + remDays + " days.");
                        
        
    }
   
    
}
