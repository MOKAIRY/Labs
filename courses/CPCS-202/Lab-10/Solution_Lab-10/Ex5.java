package Lab10;

import java.util.Scanner;

public class Ex5 {

    public static String format(int number, int width) {
        String stringNum = number + "";
        int len = stringNum.length();
        int diff = width - len;
        if (diff > 0) 
            for (int i = 1; i <= diff; i++) {
                stringNum = "0" + stringNum;
            }

        return stringNum;

    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number and its width: ");

        int number = input.nextInt();
        int width = input.nextInt();
        System.out.println(number
                + " formatted to width " + width + ": "
                + format(number, width));

    }
}
