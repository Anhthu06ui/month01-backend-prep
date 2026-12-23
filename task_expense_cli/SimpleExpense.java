import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class SimpleExpense {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Category (e.g. food, transport): ");
            String category = scanner.nextLine().trim();

            System.out.print("Amount: ");
            double amount = Double.parseDouble(scanner.nextLine().trim());

            if (category.isEmpty() || amount <= 0) {
                System.out.println("[ERROR] Category must not be empty and amount must be > 0.");
                return;
            }

            String csvFile = "expenses.csv";
            try (PrintWriter out = new PrintWriter(new FileWriter(csvFile, true))) {
                out.println(category + "," + amount);
            }

            System.out.println("[OK] Saved to " + csvFile + ": " + category + " -> " + amount);
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Amount must be a valid number.");
        } catch (IOException e) {
            System.out.println("[ERROR] Failed to write file: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}

