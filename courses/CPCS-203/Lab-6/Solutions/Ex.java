
public class CPCS203LAB6 {
public static void main(String[] args) {
//start second part
/**
 Declare 4 arrays of objects of type RationalNumber where :
list1: to store 3 rational numbers
list2: to store another 3 rational numbers
List3: stores ( List1 + List2 )
List4: stores ( List1*List2 ) .
 */
//Declare 4 arrays of objects of type RationalNumber where :
RationalNumber List1[]=new RationalNumber[3];//list1: to store 3 rational numbers
RationalNumber List2[]=new RationalNumber[3];//list2: to store another 3 rational numbers
RationalNumber List3[]=new RationalNumber[3];//here we add ( List1 + List2 )
RationalNumber List4[]=new RationalNumber[3];//and here we multiply ( List1*List2 )
//• Fill list1 and list2 arrays with data from the table.
//Filling list1 
List1[0] = new RationalNumber(3,4);
List1[1] = new RationalNumber(1,3);
List1[2] = new RationalNumber(1,2);
//Filling list2 
List2[0] = new RationalNumber(2,5);
List2[1] = new RationalNumber(1,4);
List2[2] = new RationalNumber(3,5);
//--------------------------------------------    
System.out.println("LIST1	"+"LIST2	"+"ADD	"+"MULTIPLY");
    for (int i = 0; i < List1.length; i++) {
        	 
        //filing the data with the loop by invoking the methods from the class RationalNumber
     List3[i]=List1[i].add(List2[i]);//adding
     List4[i]=List1[i].multiply(List2[i]);//multiplying
     //-----------------------Printing the result: print the content of List1 + List2 and List1*List2
        System.out.print(List1[i]+"	"+List2[i]+"	");
        System.out.print(List3[i]+"	"+List4[i]+"	\n");
     
    }
 
    }
}//class ends here
// لاتنسونا من دعائكم