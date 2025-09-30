package Lab2;

/*
 * NAME: L...#
*/

import java.util.Scanner;

public class Ex1 {

    public static void main(String[] args) {
    
    // Ask the user to enter a number in pounds
    Scanner input = new Scanner(System.in);
    System.out.print("Enter a number in pounds: ");
    double pound = input.nextDouble();
    
    // convert the number of pound to kilogram
    double kilogram = pound * 0.454;
    
    // Displau the results
    System.out.println(pound + " pounds is " + kilogram + " kilograms.");
    }
    
}

