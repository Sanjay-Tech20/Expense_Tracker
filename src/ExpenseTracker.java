import java.util.ArrayList;

public class ExpenseTracker {
    private ArrayList<Transaction> transactions ;

    public ExpenseTracker(){
        transactions = new ArrayList<>();
    }

    public void addExpense(String category, double amount) {
        Expense expense = new Expense(category, amount);
        this.transactions.add(expense);
    }

    public void addIncome(String category, double amount) {
        Income income = new Income(category, amount);
        this.transactions.add(income);
    }

    public void showTransactions() {
        for(Transaction t : this.transactions) {
            System.out.println(t);
        }

    }

    public double calculateBalance() {
        double balance = 0.0;

        for(int i = 0; i < transactions.size(); i++) {
            Transaction t = transactions.get(i);
            if (t.getCategory().equals("Salary") || t.getCategory().equals("PocketMoney")) {
                balance = balance + t.getAmount();
            } else {
                balance = balance - t.getAmount();
            }
        }

        return balance;
    }
}