import java.util.Scanner;

public class ATM {
    private final BankAccount account;
    private final Scanner scanner;

    public ATM(BankAccount account) {
        this.account = account;
        this.scanner = new Scanner(System.in);
    }

    public void showMenu() {
        System.out.println("Welcome, " + account.getOwnerName() + "!");
        boolean running = true;

        while (running) {
            System.out.println("\n--- ATM MENU ---");
            System.out.println("1. Check balance");
            System.out.println("2. Deposit money");
            System.out.println("3. Withdraw money");
            System.out.println("4. Exit");
            System.out.print("Select an option: ");

            String choice = scanner.next();

            switch (choice) {
                case "1":
                    System.out.println("Your balance: " + account.getBalance());
                    break;
                case "2":
                    handleDeposit();
                    break;
                case "3":
                    handleWithdraw();
                    break;
                case "4":
                    System.out.println("Thank you for using our ATM. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private void handleDeposit() {
        System.out.println("Enter amount to deposit (whole numbers only):");
        long amount = readValidAmount();
        account.deposit(amount);
        System.out.println("Successfully deposited " + amount);
    }

    private void handleWithdraw() {
        System.out.println("How much money to withdraw? (whole numbers only):");
        long amount = readValidAmount();

        if (account.withdraw(amount)) {
            dispenseMoney(amount);
        } else {
            System.out.println("Not enough money on your account.");
        }
    }

    private void dispenseMoney(long amount) {
        System.out.println("Dispensing notes:");
        long remaining = amount;

        for (Denomination d : Denomination.values()) {
            long count = remaining / d.getValue();
            if (count > 0) {
                System.out.println(d.getValue() + " x " + count);
                remaining %= d.getValue();
            }
        }
        System.out.println("Total dispensed: " + amount);
    }

    private long readValidAmount() {
        while (true) {
            System.out.print("> ");
            if (scanner.hasNextLong()) {
                long amount = scanner.nextLong();
                if (Denomination.canHandle(amount)) {
                    return amount;
                }
            } else {
                scanner.next();
            }
            System.out.println("Error: This amount cannot be processed. Please enter an integer.");
        }
    }
}
