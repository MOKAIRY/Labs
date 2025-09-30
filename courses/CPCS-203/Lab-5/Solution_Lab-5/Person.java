 //لاتنسونا من دعائكم
public class Person {
    //data filed names
    private String fName,lName;
    
    //constructor that initializes the instance variables
    Person(String fName,String lName){
        this.fName=fName;
        this.lName=lName;
    }
    //------------------------------------------------
    //setters or (mutators) method for each data fields
    public void SetfName(String fName){
        this.fName=fName;
    }
    public void SetlName(String lName){
        this.lName=lName;
    }
    //getters or (accessors) methods for each data fields
    public String getfName(){
         return fName;
    }
    public String getlName(){
         return lName;
    }
    //Createing a method named toString() that returns a string description for the Person object.
    public String toString(){
        return fName+" "+lName;
        
    }
     
}//class person
 //لاتنسونا من دعائكم
