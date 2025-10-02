/*
 * NAME: L...#
 */
package lab4;

import java.util.Scanner;

public class Ex2 {

    
    public static void main(String[] args) {
    
        // Generate a random number. 0 = head , 1= tail
        int num = (int)((Math.random() * 2));
        
        // Get the user answer
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your geuss 0 = head , 1= tail : ");
        int userAnswer = input.nextInt();

        // Display the result
        if ( userAnswer == num){
            System.out.println("Your answer is correct");
        }
        
        else {
            System.out.println("Your answer is incorrect");
        }
    }
    
}
