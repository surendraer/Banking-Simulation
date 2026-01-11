import java.io.*;
import java.util.*;

public class Main {
    private static final String FILE_NAME = "bank_data.txt";
    private static List<BankAccount> accounts = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        loadAccounts();

        while (true) {
            System.out.println("\n=== 🏦 BANKING SYSTEM SIMULATION ===");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Save & Exit");
            System.out.print("Select Option: ");
            
            int choice = scanner.nextInt();
            switch (choice) {
                case 1: createAccount(); break;
                case 2: performTransaction("deposit"); break;
                case 3: performTransaction("withdraw"); break;
                case 4: showAllAccounts(); break;
                case 5: saveAccounts(); System.exit(0); break;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    private static void createAccount() {
        System.out.print("Enter Account No: ");
        String accNum = scanner.next();
        System.out.print("Enter Name: ");
        String name = scanner.next();
        System.out.print("Initial Deposit: ");
        double bal = scanner.nextDouble();
        
        accounts.add(new SavingsAccount(accNum, name, bal));
        System.out.println("✅ Account created successfully!");
    }

    private static void performTransaction(String type) {
        System.out.print("Enter Account No: ");
        String accNum = scanner.next();
        for (BankAccount acc : accounts) {
            if (acc.getDetails().split(",")[0].equals(accNum)) {
                System.out.print("Enter Amount: ");
                double amt = scanner.nextDouble();
                if (type.equals("deposit")) acc.deposit(amt);
                else acc.withdraw(amt);
                return;
            }
        }
        System.out.println("❌ Account not found.");
    }

    private static void showAllAccounts() {
        for (BankAccount acc : accounts) acc.displayBalance();
    }

    
    private static void saveAccounts() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (BankAccount acc : accounts) {
                writer.write(acc.getDetails());
                writer.newLine();
            }
            System.out.println("💾 Data saved to " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    private static void loadAccounts() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                accounts.add(new SavingsAccount(parts[0], parts[1], Double.parseDouble(parts[2])));
            }
        } catch (IOException e) {
            System.out.println("Error loading data.");
        }
    }
}