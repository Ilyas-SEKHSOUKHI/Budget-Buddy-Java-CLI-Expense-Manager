import java.util.Scanner;
import service.BudgetServiceImpl;

public class Main {
    public static void main(String[] args) {
        System.out.println("=====BUDGET BUDDY=====");
        Scanner sc = new Scanner(System.in);
        BudgetServiceImpl service = new BudgetServiceImpl();
        while (true) {
            System.out.println("1. Add an expense");
            System.out.println("2. List expenses");
            System.out.println("3. Statistics");
            System.out.println("4. Search");
            System.out.println("5. Exit");
            System.out.println("");
            int choix = sc.nextInt();
            sc.nextLine();
            switch (choix) {
                case 1:
                    Boolean Expence = true;
                    while (Expence) {
                        System.out.println("Enter Title : ");
                        String Title = sc.nextLine();
                        System.out.println("Enter Amount : ");
                        Double Amount = sc.nextDouble();
                        sc.nextLine();
                        service.addExpense(Title, Amount);
                        System.out.println("Do you want to add another expense? (true/false) : ");
                        Expence = sc.nextBoolean();
                        sc.nextLine();
                    }
                    break;
                    case 2:
                        service.listExpenses();
                        break;
                    case 3:
                        service.count();
                        service.getTotal();     
                        service.getAverage();   
                        service.getMin();       
                        service.getMax();       
                        break;
                    case 4:
                        System.out.println("Search By Amount : ");
                        double searchByAmount = sc.nextDouble();
                        service.searchByAmount(searchByAmount);
                        break;
                    case 5:
                        return;
                default:
                    break;
            }
        }
    }
}
