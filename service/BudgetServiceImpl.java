package service;
import java.util.ArrayList;
import model.Expence;

public class BudgetServiceImpl implements BudgetService {
    public ArrayList<Expence> list;
    public int nextId ;
    public BudgetServiceImpl(){
        this.list = new ArrayList<>();
        this.nextId = 1;
    }
    public BudgetServiceImpl(ArrayList<Expence> list,int nextId){
        this.list = new ArrayList<>(this.list);
        this.nextId = nextId;
    }  
    public BudgetServiceImpl(BudgetServiceImpl other){
        this.list = new ArrayList<>(other.list);
        this.nextId = other.nextId;
    }
    @Override
    public void addExpense(String title,double amount){
        if(amount<=0){
            System.out.println("Error");
            return;
        }
        int id = nextId++;
        Expence expence =  new Expence(id,title,amount);
        list.add(expence);
        System.out.println("Expense has been added successfully.");
   }
   @Override
   public void listExpenses(){
        if(list.isEmpty()){
            System.out.println("No expenses have been recorded.");
            return;
        }
        for(Expence ex:list){
            System.out.println(ex);
        }
   }
   @Override
   public void getTotal(){
        if(list.isEmpty()){
            return;
        }
        double Total = 0;
        for(Expence ex:list){
            Total = ex.getAmount()+ Total;
        }
        System.out.println("Total ==> "+Total);
   }
   @Override
   public void getAverage(){
        if(list.isEmpty()){
            return;
        }
        double Total = 0;
        double NbAmounts = 0;
        for(Expence ex:list){
            Total = ex.getAmount() + Total;
            NbAmounts = 1 + NbAmounts;
        }
        double moyenne = Total / NbAmounts;
        System.out.println("Average ==> "+moyenne);
   }
   @Override
   public void getMin(){
        if(list.isEmpty()){
            return;
        }
        Expence min = list.get(0);
        for (Expence ex : list) {
            if (ex.getAmount() < min.getAmount()) {
                min = ex;
            }
        }
        System.out.println("Min : " + min);
   }
   @Override
   public void getMax(){
        if(list.isEmpty()){
            return;
        }
        Expence max = list.get(0);
        for(Expence ex:list){
            if(ex.getAmount()>max.getAmount()){
                max = ex;
            }
        }
        System.out.println("Max : "+ max);
   }
   @Override
   public void searchByAmount(double amount){
        if(list.isEmpty()){
            return;
        }
        for(Expence ex:list){
            if(ex.getAmount()==amount){
                System.out.println(ex);
            }
        }
   }
   @Override
   public void count(){
        int count = 0;
        if(list.isEmpty()){
            System.out.println("Count ==> "+count);
            return;
        }
        for(Expence ex:list){
            count = 1 + count;
        }
        System.out.println("Count ==> "+count);
   }  
}
