//simple explnation
//constructor is a special method in java that is used to initialize objects
//has the same name as that of the class
//does not have any return type
// if you do not create a class constructor yourself, Java creates one for you
//A constructor cannot be abstract or static or final.
//---------------------------------------------------
//its better to use the keyword "this." for more info search "Java this keyword"
public class Rectangle {
    private double width;
    private double height;
     //the default  no arg constructor
    public Rectangle(){
        this.width=1;
        this.height=1;
    }
    //constructor with the specified width and height
    public Rectangle(double width,double height){
        this.width=width;
        this.height=height;
    }
    //the setters methods or(mutators)
     //it dosent matter which one you start with setters or getters
    public void SetWidth(double width){
        this.width=width;
    }
    public void SetHeight(double height){
        this.height=height;
    }
    //getters methods or(accessors)
    public double GetWidth(){
        return this.width;
        }
    public double GetHeight(){
        return this.height;
        }
    //finished part 1
    //start part 2
    
    public double getArea(){//law of area is a*b for a Rectangle
        double Area=this.height*this.width;
        return Area;
    }
    public double getPerimeter(){//law of Perimeter is 2*(a+b) for a Rectangle
        double Perimeter=2*(this.height+this.width);
        return Perimeter;   
    }
    //the method that will return the rectangle information
    public String toString(){
        
    return //use it like a whole print line
    "width =" + this.width 
    + "\nHeight = " + this.height 
    + "\nArea = " + this.getArea() 
    + "\nPerimeter = " + this.getPerimeter();
    }
    //finished part 2
     //now we create the java main class
}
//لاتنسونا من دعائكم   
