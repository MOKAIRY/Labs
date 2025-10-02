/*
 * NAME: L...#
 */

package Lab6;

import java.util.Scanner;

public class Ex5 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the first city: ");
        String city1 = input.nextLine();
        System.out.print("Enter the second city: ");
        String city2 = input.nextLine();
        System.out.print("Enter the third city: ");
        String city3 = input.nextLine();
        if ((city2.compareToIgnoreCase(city1) < 0) && (city2.compareToIgnoreCase(city3) < 0)) {
            String x = city1;
            city1 = city2;
            city2 = x;
        }
        if ((city3.compareToIgnoreCase(city1) < 0) && (city3.compareToIgnoreCase(city2) < 0)) {
            String x = city1;
            city1 = city3;
            city3 = x;
        }
        if ((city1.compareToIgnoreCase(city3) < 0) && (city1.compareToIgnoreCase(city2) < 0)) {
            String x = city3;
            city3 = city2;
            city2 = x;
        }
        System.out.println("the three cities in alphabetical order are " + city1 + " " + city2 + " " + city3);
    }

}
