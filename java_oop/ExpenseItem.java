public class ExpenseItem {
    private final String title;
    private final double amount;

    public ExpenseItem(String title, double amount) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title is required");
        }
        if (amount < 0) {
            throw new IllegalArgumentException("Amount must be >= 0");
        }
        this.title = title.trim();
        this.amount = amount;
    }

    public String getTitle() {
        return title;
    }

    public double getAmount() {
        return amount;
    }

    public static void main(String[] args) {
        ExpenseItem item = new ExpenseItem("Lunch", 120.0);
        System.out.println(item.getTitle() + " - " + item.getAmount());
    }
}
