//you can put any letter ... e,s,a....; 
public class SimpleGeneric <T> {
//making an object from the genric letter    
private T obj;
//use insert code
//getters
    public T getObj() {
        return obj;
    }
//setters

    public void setObj(T obj) {
        this.obj = obj;
    }
//constructors

    public SimpleGeneric(T obj) {
        this.obj = obj;
    }
   public SimpleGeneric() {
       
    } 
//---------------------------
public void print(){
    System.out.println("Object:"+obj);   
}
public void printType(){
    System.out.println("Type:"+obj.getClass().getName());    
}
}
