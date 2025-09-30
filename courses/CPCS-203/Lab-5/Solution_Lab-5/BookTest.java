 import java.util.*;
 import java.io.*;
public class BookTest {
    public static void main(String[] args) {
    Scanner ABDO = new Scanner (System.in);
    //At the beginning of code print total number of books
    System.out.println("the total number of books: "+Book.Getcount()); 
    //( should print zero) by call static method
    System.out.println("######################################");
    Book num1=new Book("java", "Ali", "Ahmed", 2008);//first object
    //For the second object, read the information from user
    System.out.println("Enter book title:");
    String BookTitle=ABDO.next();
    System.out.println("Enter first and last name of author:");
    String fName=ABDO.next();
    String lName=ABDO.next();
    System.out.println("Enter year");
    int year=ABDO.nextInt();
    Book num2=new Book(BookTitle,fName,lName,year);
    //------------------------------
    //For the third object, use the second constructor to initialize the data fields
    Person name=new Person("Mohammed","Ali");
    Book num3=new Book("java2",name,2018);
    //------------------------------------
    //Display the all books information by invoking their toString() methods 
        System.out.println("##########books information##########");
        System.out.println(num1.toString());                
        System.out.println(num2.toString());
        System.out.println(num3.toString());
        System.out.println("######################################");
        //Print again total number of books ( should print 3)
        System.out.println("the total number of books: "+Book.Getcount()); 
    }//main method

}//class booktest
 //لاتنسونا من دعائكم
