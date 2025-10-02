 //the super class or the father
//remember to use insert code

public class Circle {
    //data fields
    private double radius;
    private String color;
//-----------------------------------------
    //constructors
    public Circle() {
         this.radius = 1.0;
         this.color = "red";

    }
     public Circle(double radius) {
        this.radius = radius;
        this.color = "red";

    }
     public Circle(double radius, String color) {
        this.radius = radius;
        this.color = color;
    }
     //-------------------------------------
    //setters(Mutators) and getters(Accessors)

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
    //-----------------------------------
    //methods
    
     public double getArea(){
        return radius*radius*Math.PI;
        
    }

    @Override
    public String toString() {
        return  "radius=" + radius + ",color=" + color   ;
    }
    

}//class circle ends here
