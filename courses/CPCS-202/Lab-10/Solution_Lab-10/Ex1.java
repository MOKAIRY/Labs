package Lab10;

/*
 * NAME: L...#
 */

import java.util.Scanner;


public class Ex1 {
    
    public static int count(String str, char a) {
        int count = 0;
        
        for (int i = 0; i < str.length(); i++) {
            if(str.charAt(i) == a)
                count++;
        }
        return count;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter a string: ");
        String str = input.nextLine();
        
        System.out.print("Enter a character: ");
        char a = input.next().charAt(0);
        
        System.out.println("The number of occurrences of the character in the string is: "
                + count(str, a));
    }
    
}
