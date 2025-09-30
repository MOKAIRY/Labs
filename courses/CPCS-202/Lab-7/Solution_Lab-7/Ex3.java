/*
 * NAME: L...#
 */

package Lab7;

public class Ex3 {

    public static void main(String[] args) {

        int ten = 10000, total = 0;
        
        for (int i = 1; i <= 14; i++) {
            ten += (ten * 0.05);
            if(i == 10)
                System.out.println("ten = " + ten);
            if(i > 10)
                total += ten;
        }
        System.out.println("total = " + total);
        
        
    }
    
}
