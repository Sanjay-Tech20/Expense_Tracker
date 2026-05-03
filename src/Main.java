import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ExpenseTracker tracker = new ExpenseTracker();
        Scanner sc = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("Smart Expense Tracker App ....");
            System.out.println("Enter 1 For Add Income and Category");
            System.out.println("Enter 2 for Add Expense and Category");
            System.out.println("Enter 3 for Calculate Balance");
            System.out.println("Enter 4 for Exit........\n");
            System.out.print("Enter Your Choice :: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Enter Your Salary/PocketMoney and Category");
                    double inc = sc.nextDouble();
                    String cat = sc.next();
                    tracker.addIncome(cat, inc);
                    break;
                case 2:
                    System.out.println("Enter Your Expense and Category");
                    double exp = sc.nextDouble();
                    String category = sc.next();
                    tracker.addExpense(category, exp);
                    break;
                case 3:
                    System.out.println("Your Balance is :" + tracker.calculateBalance());
                    break;
                default:
                    System.out.println("Please Enter Valid Choice");
            }
        } while(choice != 4);

    }
}