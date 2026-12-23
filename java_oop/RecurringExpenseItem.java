public class RecurringExpenseItem extends ExpenseItem {
    private final int billingCycleDays;

    public RecurringExpenseItem(String title, double amount, int billingCycleDays) {
        super(title, amount);
        if (billingCycleDays <= 0) {
            throw new IllegalArgumentException("Billing cycle must be > 0");
        }
        this.billingCycleDays = billingCycleDays;
    }

    public int getBillingCycleDays() {
        return billingCycleDays;
    }

    public double estimateMonthlyCost() {
        return (getAmount() / billingCycleDays) * 30.0;
    }
}
