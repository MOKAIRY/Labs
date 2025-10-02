
package lab9;

import java.util.ArrayList;// importing arrayList
import java.util.Scanner;// importing Scanner


public class ShoppingCart {
    public static void main(String [] args){// Ammar :)
        
        Scanner input = new Scanner(System.in);
// Create a cart - Declare and instantiate a variable cart to be an empty ArrayList of type Items.
        ArrayList<Items>  cart = new ArrayList<Items>();
        
        boolean ifNn = true;// this boolean variable changes to false when the user enters [Nn]
        do{
            
           // read the name of the item
                String name ;
                System.out.print("Enter the name of the item: ");
                // this loop will run until the name is filled
                do{
                    name = input.nextLine();// used nextLine() because name may be more than 1 word
                }while(name.isEmpty());
                
            // read the price per unit
            System.out.print("Enter the unit price: ");
            double price = input.nextDouble();
            // read the quantity
            System.out.print("Enater the quantity: ");
            int quantity = input.nextInt();
            // creat an Items object and add it to Arraylist
            cart.add(new Items(name,price,quantity));
            

            // ask the user if he wants to Continue Shopping 
                System.out.print("Continue Shopping (y/n)? ");
            if(input.next().matches("[nN]"))
                ifNn = false;
// you can use a break; statement as well
// remember a break statement would terminate the loop 
// so the statements after break; will not be excuted 

        }while(ifNn);
        
        System.out.println("Final Shopping Cart Totals");
        System.out.println("---------------------------------------------------");
        System.out.printf("%-15s%-15s%-15s%-15s\n","ItemName","Unit price","Quantity","price * Quantity");
        
        double total = 0;
// Create a loop that gets each item from the cart.
        for (int j = 0; j < cart.size(); j++) {
            // Print each item
            System.out.println(cart.get(j).toString());
            // Add up the total price
            total += cart.get(j).getUnitPrice() * cart.get(j).getQuantity();
        }
        // Print out cart totals
        System.out.println("Total amount in the cart "+ total+" SR");
        
    }
}
