// import java.util.*;
// import java.io.*;
public class testApplication {
    public static void main(String[] args) {
//        Scanner ABDO = new Scanner (System.in);

SimpleGeneric <String> a =new SimpleGeneric("Hello Generic");//nameoftheclass <type> AnyNameorLetter=new nameoftheclass();
 a.print();
a.printType();
SimpleGeneric <Double> b =new SimpleGeneric(5.5);
b.print();
b.printType();
    }

}