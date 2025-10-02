//Aggregation in Java is a relationship between two classes
//that is best described as a "has-a" and "whole/part" relationship. 
//It is a more specialized version of the association relationship. 
//The aggregate class contains a reference to another class and is said to have the ownership of that class.
//the point of Aggregation=to maintain code reusability
public class Book {
    
    private String title;
    private Person author;
    private int publishYear;
    //static means =the particular member belongs to a type itself, rather than to an instance of that type.
    //This means we'll create only one instance of that static member that is shared across all instances of the class.
    private static int count=0;//a data filed to store the total number of Book objects created 
    //-----------------------------------
    //two constructor
    //the first constructor with full arguments (title, fName, lName, publishYear)
     Book(String title,String fName,String lName, int publishYear){
         this.title=title;
         this.publishYear=publishYear;
         this.author=new Person(fName,lName);//Aggregation concept
         count++;
     }
     //the second constructor with full arguments (title, Person object, publishYear)
    Book(String title,Person object, int publishYear){
       this.title=title;
       this.author=object;
       this.publishYear=publishYear;
         count++;
    }
    //-------------------------------------------------
    //setters or (mutators) method for   data fields
    public void Settitle(String title){
        this.title=title;
    }
    public void Setauthor(Person object){//Aggregation concept
        author=object;
    }
    public void SetpublishYear(int publishYear){
        this.publishYear=publishYear;
    }
    //-------------------------------------------------
    //getters or (accessors) methods for   data fields
    public String gettitle(){
         return title;
    }
    public int getpublishYear(){
         return publishYear;
    }
    public Person getauthor(){
         return author;
    }
    //Createing a static method named getCount() to return total number of Book instances
     public static int Getcount(){
        return count;     
     }
     //Createing a method named toString() that returns a string description for the book object
    public String toString(){
        return title+", "+author.toString()+", "+publishYear;//////check
        
    }
    
}//class book
 //لاتنسونا من دعائكم
