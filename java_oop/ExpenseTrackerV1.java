import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExpenseTrackerV1 {
    record Entry(String category, double amount) {}

    public static void main(String[] args) {
        List<Entry> entries = new ArrayList<>();
        entries.add(new Entry("food", 120.0));
        entries.add(new Entry("transport", 45.0));
        entries.add(new Entry("food", 80.0));
        entries.add(new Entry("books", 150.0));

        Map<String, Double> totalsByCategory = new HashMap<>();
        double grandTotal = 0.0;

        for (Entry e : entries) {
            totalsByCategory.merge(e.category(), e.amount(), Double::sum);
            grandTotal += e.amount();
        }

        System.out.println("=== Expense Summary ===");
        totalsByCategory.forEach((cat, sum) ->
            System.out.printf("%-12s : %.2f%n", cat, sum)
        );
        System.out.printf("Total        : %.2f%n", grandTotal);
    }
}

