package service;
 public interface BudgetService {
    public void addExpense(String title,double amount);
    public void listExpenses();
    public void getTotal();
    public void getAverage();
    public void getMin();
    public void getMax();
    public void searchByAmount(double amount);
    public void count();
}
