/*
 * NAME: L...#
 */

package lab6;

import java.util.Scanner;

public class Ex2 {

    public static void main(String[] args) {

        // Ask the user to enter a letter
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a letter: ");
        char letter = input.nextLine().charAt(0);
        
        // Display the result
        if (Character.isLetter(letter))
        {
            switch(Character.toLowerCase(letter))
            {
                case 'a': 
                case 'e': 
                case 'i': 
                case 'o': 
                case 'u': System.out.println(letter + " is a vowel"); break;
                default : System.out.println(letter + " is a consonant");
            }
        }
        else
            System.out.println(letter + " is an invalid input");
    }
    
}
