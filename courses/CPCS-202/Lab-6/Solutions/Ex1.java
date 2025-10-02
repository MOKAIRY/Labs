/*
 * NAME: L...#
 */
package Lab6;

public class Ex1 {

    public static void main(String[] args) {

        int randomNumber1 = -20 + (int) (Math.random() * 41);
        int randomNumber2 = -20 + (int) (Math.random() * 41);

        if (randomNumber1 < 0) {
            randomNumber1 = Math.abs(randomNumber1);
        }
        if (randomNumber2 < 0) {
            randomNumber2 = Math.abs(randomNumber2);
        }

        if (randomNumber1 > randomNumber2) {
            System.out.println(randomNumber1 + " is greater than " + randomNumber2);
        } else {
            System.out.println(randomNumber2 + " is greater than " + randomNumber1);
        }

    }

}
