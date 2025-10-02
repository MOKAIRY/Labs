package Lab8;

/*
 * NAME: L...#
 */
public class Ex4 {

    public static void main(String[] args) {

        int heads = 0, tails = 0, coin = 0;
        
        for (int i = 0; i < 1000000; i++) {
            coin = (int) (Math.random() * 2);
            if(coin == 0)
                heads++;
            else
                tails++;
        }
        System.out.println("Heads: " + heads);
        System.out.println("Tails: " + tails);
    }
    
}
