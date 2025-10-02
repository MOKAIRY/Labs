/*
 * NAME: L...#
 */

package Lab9;

import java.util.Scanner;

public class Ex4 {
    
    public static void printMatrix(int n) {
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int num = (int) (Math.random() * 2);
                System.out.print(num + " ");
            }
            System.out.println("");
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        
        int n = input.nextInt();
        
        printMatrix(n);
    }
    
}
