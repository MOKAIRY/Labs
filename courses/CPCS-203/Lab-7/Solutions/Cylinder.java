 //the subclass or the son
//remember to use insert code

public class Cylinder extends Circle {
 //data field   
private double hieght;
//--------------------------------------------------
//constructors
    public Cylinder() {}
    public Cylinder(double radius,double hieght) {
       //super must comes first here 
       //if you put this.hieght=hieght; you will get an error try it and see
        super(radius);//take it from th father class
       this.hieght=hieght;
    }
     public Cylinder(double radius,double hieght,String color) {
         super(radius,color);
          this.hieght=hieght;
     }
    //-----------------------------------------------------------------
     //setters(Mutators) and getters(Accessors)
    public double getHieght() {
        return hieght;
    }

    public void setHieght(double hieght) {
        this.hieght = hieght;
    }
    //----------------------------------------------
    //methods
    public double getbaseArea(){
    return super.getArea();

    }
    public double getVolume(){
        return super.getArea()*getHieght();
    }
     
    //area of cylinder 2πrh+2πr2
@Override //we are overriding it from the super clas bcuz 
        //we have the same name and parameters for 2 methods
    public double getArea(){
    return ((2*Math.PI*super.getRadius()*getHieght())+(2*getbaseArea()));
        
    }

    @Override//adding this word(@Override) change nothing in your code
    //just to let you know this method has been overridden
    public String toString() {
        return "Base "+super.toString()
               +",height="+getHieght()
               +",base area="+getbaseArea()
               +"\n"
               +"Surface area="+getArea()
               +",volume="+getVolume();}
 
    
    
    
    

    
     
}//class clyinder ends here
