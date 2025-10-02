/*
 * NAME: L...#
 */
package lab4;

import java.util.Scanner;

public class Ex1 {

    
    public static void main(String[] args) {
        
        // Generate two random single digit integers
        int num1 = (int)(Math.random() * 10);
        int num2 = (int)(Math.random() * 10);
        
        // if the number1 smaller than number2, swap number1 with number2
        if (num1 < num2){
            int temp = num1;
            num1 = num2;
            num2 = temp;
        }
        
        // Get the answer from the user
        Scanner input = new Scanner(System.in);
        System.out.print("What is " + num1 + " - " + num2 + "? ");
        int userAnswer = input.nextInt();
        
        // The answer
        int answer = num1 - num2;
        
        // Display the result
        if (userAnswer == answer)
            System.out.println("You are correct!");
        
        else {
            System.out.println("Your answer is wrong");
            System.out.println(num1 + " - " + num2 + " is " + answer);
        }
        
        
    }
    
}
