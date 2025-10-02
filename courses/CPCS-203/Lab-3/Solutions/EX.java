 
import java.io.FileNotFoundException;
import java.io.*;
 import java.util.*;
  
public class CPCS203Lab3 {
    public static void main(String[] args) throws FileNotFoundException {
      //Start part 1
        File inputFile = new File("file1.txt");
        
        File outputFile = new File("file2.txt");
        
        PrintWriter pw = new PrintWriter(outputFile);
        
        Scanner ABDO = new Scanner(inputFile);
        
        while (ABDO.hasNext()) {//to only extract numbers we need to put them in a string and use replaceALL method
            String numonly = ABDO.nextLine();
            String getnum = numonly.replaceAll("[\\D]", " ");//"[^\\d]" gives the same result
            pw.println(getnum + " ");
        }
        pw.flush();
        pw.close();
        ABDO.close();
//    part 1 finished
//the start of part 2
        Scanner ABDO1 = new Scanner(outputFile);
        while(ABDO1.hasNext()){//the loop to determine the prime numbers
            boolean Flag = true;
            int check = ABDO1.nextInt();
            for (int i = 2; i <= check / 2; i++) {
                 if(check % i == 0 ){
                Flag=false;
            
                break; }
            }//end of for loop/small loop
            if (Flag) {
                System.out.print(check + " ");   }
    }//end of while loop
        ABDO1.close();
}}