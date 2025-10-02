//RationalNumber=a number that can be represented as the quotient p/q of two integers such that q ≠ 0 
//numerator=البسط
//denominator=المقام
//( a/b ) (numerator/denominator) where a and b are integers, (3/4, 1/3, 1/2. etc.).
//لاتنسخ ومنت فاهم يابروه!
//طب علي خاص اذا منت فاهم
public class RationalNumber {
// start first part
//first point
//Declare the numerator and the denominator as private data fields.
private int numerator,denominator;
//second point
//Define a constructor to initialize the data fields.
public RationalNumber (int numer, int denom){
    numerator=numer;
    denominator=denom;
}
//---------------------------------------------------------
//third point 
//Implement all the needed methods to perform the addition and multiplication operations as follows.
// a/b + c/d = (ad + bc)/bd 
// a/b × c/d = ac/bd 
//commonDenominator =a common multiple of the denominators of a number of fractions
//addition 
public RationalNumber add(RationalNumber op2){
    int CommonDenominator= denominator * op2.denominator ;
    
    int SumOfnumerator=(op2.numerator * denominator)+(numerator * op2.denominator);
    
    return new RationalNumber(SumOfnumerator,CommonDenominator);   
}
//------------------------------------------------------------
//multiplication
// a/b × c/d = ac/bd 
public RationalNumber multiply(RationalNumber op2){
    int numer1=op2.numerator*numerator;
    int denom1=op2.denominator*denominator;
    
    return new RationalNumber(numer1,denom1);       
}
//------------------------------------------------------------
// lastly fourth point Implement the toString( ) method to print object data. 
public String toString(){
    return numerator+ "/" + denominator;
}
//finished the first part 
}
