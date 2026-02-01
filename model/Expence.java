package model;

public class Expence {
    private int id;
    private String title;
    private double amount;
    //private String date;
    public Expence(){
        this.id = 0;
        this.title = "Null";
        this.amount = 0.0;
        //this.date = "00/00/00";
    }
    public Expence(int id,String title,double amount){
        this.id = id;
        this.title = title;
        this.amount = amount;
        //this.date = date;
    }
    public Expence(Expence other){
        this.id = other.id;
        this.title = other.title;
        this.amount = other.amount;
        //this.date = other.date;
    }
    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id = id;
    }
    public String getTitle(){
        return title;
    }
    public void setTitle(String title){
        this.title = title;
    }
    public double getAmount(){
        return amount;
    }
    public void setAmount(double amount){
        this.amount = amount;
    }
    @Override
    public String toString(){
        return (
            " ID ==> "+id+
            " Title ==> "+title+
            " Amount ==> "+amount
        );
    }
}