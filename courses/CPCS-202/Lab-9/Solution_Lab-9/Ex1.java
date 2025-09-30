/*
 * NAME: L...#
 */

package Lab9;

import java.util.Scanner;

public class Ex1 {
    
    public static int countLetters(String s) {
        
        int count = 0;
        
        for (int i = 0; i < s.length(); i++) {
            if((s.charAt(i) >= 65 && s.charAt(i) <= 90) || (s.charAt(i) >= 97 && s.charAt(i) <= 122))
                count++;
        }
        return count;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter a string: ");
        String s = input.nextLine();
        
        System.out.println("the number of letters in the string is: " + countLetters(s));
    }
    
}
