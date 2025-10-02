/*
 * NAME: L...#
 */

package Lab7;

import java.util.Scanner;

public class Ex4 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a string 1 : ");
        String s1 = input.nextLine();
        System.out.print("Enter a string 2 : ");
        String s2 = input.nextLine();

        String p = "";

        for (int i = 0; i < s1.length(); i++) {

            if (s1.charAt(i) == s2.charAt(i)) {
                p += s1.charAt(i);
            } else {
                break;
            }
        }
        if (p.length() != 0) {
            System.out.println("The common prefix is " + p);
        }
        else
            System.out.println(s1 + " and " + s2 + " have mo common prefix");
    }

}
