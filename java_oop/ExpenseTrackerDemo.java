import java.util.ArrayList;
import java.util.List;

public class ExpenseTrackerDemo {
    public static void main(String[] args) {
        List<ExpenseItem> items = new ArrayList<>();
        items.add(new ExpenseItem("Lunch", 120.0));
        items.add(new ExpenseItem("Bus ticket", 45.0));
        items.add(new RecurringExpenseItem("Cloud API", 60.0, 30));

        double total = 0.0;
        for (ExpenseItem item : items) {
            System.out.println("- " + item.getTitle() + ": " + item.getAmount());
            total += item.getAmount();
        }
        System.out.println("Total: " + total);
    }
}
