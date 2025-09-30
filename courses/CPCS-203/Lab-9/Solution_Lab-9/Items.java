
package lab9;

public class Items {
    private String itemName;
    private double unitPrice;
    private int quantaty;
    
    public Items(){
    }
    
    public Items(String itemName,double unitPrice,int quantaty){
        this.itemName = itemName;
        this.unitPrice =unitPrice;
        this.quantaty =quantaty;//AMMAR :)
    }
    
    public String getItemName(){
        return itemName;
    }
    
    public void setItemName(String itemName){
        this.itemName =itemName;
    }
    //AMMAR
    public double getUnitPrice(){
        return unitPrice;
    }
    
    public void setUnitPrice(double unitPrice){
        this.unitPrice = unitPrice;
    }
    
    public int getQuantity(){
        return quantaty;
    }
    
    public void setQuantity(int quantaty){
        this.quantaty =quantaty;
    }
    
    
    // override the toString method 
    @Override 
    public String toString(){
        return String.format("%-15s%-15.1f%-15d%-15.1f",itemName,unitPrice,quantaty,getQuantity()*getUnitPrice());
    }
}

