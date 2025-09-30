/*
 * NAME: L...#
 */
package lab5;

import java.util.Scanner;

public class Ex2 {

    public static void main(String[] args) {
        
        
        // Get the number from the user
        Scanner input = new Scanner(System.in);
        System.out.print("scissor (0), rock (1), paper (2): ");
        int user = input.nextInt();
        
        // Generate the number from the comupter
        int computer = (int) (Math.random() * 3);
        
        switch (computer)
        {
            case 0: System.out.print("The computer is scissor. "); break;
            case 1: System.out.print("The computer is rock. "); break;
            case 2: System.out.print("The computer is paper. "); break;
        }
        
        switch (user)
        {
            case 0: System.out.print("You are scissor. "); break;
            case 1: System.out.print("You are rock. "); break;
            case 2: System.out.print("You are paper. "); break;

        }
        // Displey the result
        if ((user == 0) && (computer == 0) || (user == 1) && (computer == 1) || (user == 2) && (computer == 2))
        {
            System.out.println("It is a draw");
        }
        
        else if ((user == 0) && (computer == 2) || (user == 1) && (computer == 0) || (user == 2) && (computer == 1))
        {
            System.out.println("You won");
        }
        
        else 
        {
            System.out.println("You lose");
        }
        
                
                
    }
    
    
}
