/*
 * NAME: L...#
 */
package lab7;

import java.util.Scanner;

public class Ex5 {

    public static void main(String[] args) {

        int i = 1;
        int j = 3;
        double sum = 0;
        
        while (i <= 97) {
            
            sum += (double)i / j;
            i = i + 2;
            j = j + 2;
        }
        System.out.println(sum);
    }
    
}
