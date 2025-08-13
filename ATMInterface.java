import java.util.Scanner;

class BankAccount {
    private double balance;

    public BankAccount(double startingBalance) {
        if (startingBalance >= 0) {
            this.balance = startingBalance;
        } else {
            this.balance = 0;
        }
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful. Current balance: " + balance);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful. Current balance: " + balance);
        }
    }

    public void checkBalance() {
        System.out.println("Your current balance is: " + balance);
    }
}

class ATM {
    private BankAccount account;
    private Scanner scanner;

    public ATM(BankAccount account) {
        this.account = account;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        int choice;
        do {
            displayMenu();
            choice = getUserChoice();
            performAction(choice);
        } while (choice != 4);

        System.out.println("Thank you for using our ATM service.");
    }

    private void displayMenu() {
        System.out.println("\n=== ATM Menu ===");
        System.out.println("1. Withdraw");
        System.out.println("2. Deposit");
        System.out.println("3. Check Balance");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    private int getUserChoice() {
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Enter a number between 1 and 4: ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    private void performAction(int choice) {
        switch (choice) {
            case 1:
                System.out.print("Enter withdrawal amount: ");
                double withdrawAmount = getPositiveDouble();
                account.withdraw(withdrawAmount);
                break;
            case 2:
                System.out.print("Enter deposit amount: ");
                double depositAmount = getPositiveDouble();
                account.deposit(depositAmount);
                break;
            case 3:
                account.checkBalance();
                break;
            case 4:
                break;
            default:
                System.out.println("Invalid choice. Please select again.");
        }
    }

    private double getPositiveDouble() {
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid input. Please enter a valid number: ");
            scanner.next();
        }
        double amount = scanner.nextDouble();
        if (amount < 0) {
            System.out.println("Amount cannot be negative. Setting to 0.");
            return 0;
        }
        return amount;
    }
}

public class ATMInterface {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(500.00); // starting balance
        ATM atm = new ATM(account);
        atm.start();
    }
}
