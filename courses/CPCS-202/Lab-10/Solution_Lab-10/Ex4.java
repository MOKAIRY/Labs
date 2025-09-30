/*
 * NAME: L...#
 */

package Lab10;

import java.util.Scanner;

public class Ex4 {
    
    public static long pow(long base, long exponent) {
        
        long result = 1;
        
        for (int i = 1; i <= exponent; i++) {
            result *= base;
        }
        return result;
    }
    
    public static long mersennePrimes(int p) {
        
        return pow(2,p) - 1;
    }
    
    public static boolean isPrime(long s) {
        
        for (int i = 2; i < s / 2; i++) {
            
            if(s % i == 0)
                return false;
        }
        return true;
    }
    

    public static void main(String[] args) {

        System.out.println("P        2^p - 1");
        System.out.println("----------------------");
        
        Scanner input = new Scanner(System.in);
        
        for (int i = 2; i <= 31; i++) {
            
            if(isPrime(i)) {
                
                long result = mersennePrimes(i);
                
                if(isPrime(result))
                    System.out.println(i + "       " + result);
            }
        }
    }
    
}
