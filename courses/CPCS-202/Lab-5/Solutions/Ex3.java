/*
 * NAME: L...#
*/

package Lab5;

import java.util.Scanner;


public class Ex3 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter the package weight: ");
        int userWeight = input.nextInt();
        
        if(userWeight > 0 && userWeight <= 1)
            System.out.println("The shippimg cost is $3.5");
        else if(userWeight > 1 && userWeight <= 3)
                System.out.println("The shippimg cost is $5.5");
        else if(userWeight > 3 && userWeight <= 10)
                System.out.println("The shippimg cost is $8.5");
        else if(userWeight > 10 && userWeight <= 20)
                System.out.println("The shippimg cost is $10.5");
        else
            System.out.println("The package cannot be shipped.");
    }
    
}
