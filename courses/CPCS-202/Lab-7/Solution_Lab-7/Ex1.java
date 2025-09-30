/*
 * NAME: L...#
 */
package lab7;

import java.util.Scanner;

public class Ex1 {

    public static void main(String[] args) {

        // Ask the user to enter an integer
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int n = input.nextInt();
        
        int div = 7;
        int i = 0;
        while (i < n) {
       
            System.out.println(div);
            div += 7;
            i++;
        }
        
        
    }
    
}
