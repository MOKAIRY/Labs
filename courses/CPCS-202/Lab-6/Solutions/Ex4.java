/*
 * NAME: L...#
 */
package Lab6;

import java.util.Scanner;

public class Ex4 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        boolean SSN = false;

        System.out.print("Enter a SSN: ");
        String number = input.next();

        if (number.length() != 11) {
            System.out.println(number + " is an invalid social security number");
        }
        if (number.length() == 11) {
            for (int i = 0; i < number.length(); i++) {
                if (i == 3 && i == 6) {
                    if (number.charAt(i) < 48 || number.charAt(i) > 57) {
                        SSN = true;
                    } else {
                        SSN = false;
                    }
                }

                if (number.charAt(i) >= 48 && number.charAt(i) <= 57) {
                    SSN = true;
                } else {
                    SSN = false;
                }
            }

            if (SSN) {
                System.out.println(number + " is a valid social security number");
            } else {
                System.out.println(number + " is an invalid social security number");
            }
        }
    }

}
