/*
 * NAME: L...#
 */
package lab6;

import java.util.Scanner;

public class Ex3 {

    public static void main(String[] args) {

        // Ask the user to enter two characters
        Scanner input = new Scanner(System.in);
        System.out.print("Enter two characters: ");
        String char0 = input.nextLine();
        char c1 = char0.charAt(0);
        char c2 = char0.charAt(1);

        // Display the results
        switch (c1) {
            case 'M':
                switch (c2) {
                    case '1':
                        System.out.println("Mathematics Freshman");
                        break;
                    case '2':
                        System.out.println("Mathematics Sophomore");
                        break;
                    case '3':
                        System.out.println("Mathematics Junior");
                        break;
                    case '4':
                        System.out.println("Mathematics Senior");
                        break;
                    default:
                        System.out.println("Invalid input");
                }
                break;

            case 'C':
                switch (c2) {
                    case '1':
                        System.out.println("Computer Science Freshman");
                        break;
                    case '2':
                        System.out.println("Computer Science Sophomore");
                        break;
                    case '3':
                        System.out.println("Computer Science Junior");
                        break;
                    case '4':
                        System.out.println("Computer Science Senior");
                        break;
                    default:
                        System.out.println("Invalid input");
                }
                break;

            case 'I':
                switch (c2) {
                    case '1':
                        System.out.println("Information Technology Freshman");
                        break;
                    case '2':
                        System.out.println("Information Technology Sophomore");
                        break;
                    case '3':
                        System.out.println("Information Technology Junior");
                        break;
                    case '4':
                        System.out.println("Information Technology Senior");
                        break;
                    default:
                        System.out.println("Invalid input");
                }
                break;

            default:
                System.out.println("Invalid input");
        }

    }

}
