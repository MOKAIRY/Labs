/*
 * NAME: L...#
 */

package Lab9;

public class Ex2 {
    
    public static int getPentagonalNumber(int n) {
        
        int number = 1;
        
        number = (int)(n * (3 * n - 1) / 2.0);
        
        return number;
    }

    public static void main(String[] args) {

        int n = 1;
        
        for (int i = n; i <= 100; i++) {
            System.out.print(getPentagonalNumber(i) + " ");
            if(i % 10  == 0)
                System.out.println("");
        }
        System.out.println("");
    }
    
}
