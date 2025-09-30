/*
 * NAME: L...#
 */

package Lab9;

import java.util.Scanner;

public class Ex5 {
    
    public static boolean validOrNot(String pass) {
        boolean vOrIn = false;
        
        int countDigit = 0;
        
        if(pass.length() < 8)
            return vOrIn;
        
        for (int i = 0; i < pass.length(); i++) {
            if (!Character.isLetterOrDigit(pass.charAt(i))) {
                vOrIn = false;
                return vOrIn;
            }
        }
        
        for (int i = 0; i < pass.length(); i++) {
            if (Character.isDigit(pass.charAt(i))) {
                countDigit++;
            }
            if (countDigit >= 2) {
                vOrIn = true;
                return vOrIn;
            }
        }
        return vOrIn;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        
        String pass = input.nextLine();
        
        boolean p = validOrNot(pass);
        
        if(p)
            System.out.println("Valid Password");
        else
            System.out.println("Invalid Password");
    }
    
}
