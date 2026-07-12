import java.util.Scanner;

/**
 * Bank Management System
 */
class Person {
    private String name;
    private int age;

    // Encapsulation 
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void displayPersonInfo() {
        System.out.printf("Customer Name: %s\nAge: %d\n", name, age);
    }
}

// Inheritance 
class BankAccount extends Person {
    private String accountNumber;
    private double balance;

    public BankAccount() {
        this.balance = 0.0;
    }

    public void createAccount(Scanner scanner) {
        System.out.print("Enter Customer Name: ");
        scanner.nextLine(); 
        setName(scanner.nextLine());

        System.out.print("Enter Age: ");
        setAge(scanner.nextInt());

        System.out.print("Enter Account Number: ");
        scanner.nextLine(); 
        this.accountNumber = scanner.nextLine();

        System.out.print("Enter Initial Balance: ");
        this.balance = scanner.nextDouble();

        System.out.println("Account successfully created!");
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Successfully deposited ₹" + amount + ". New balance: ₹" + balance);
        } else {
            System.out.println("Error: Deposit amount must be greater than zero.");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Withdrawal amount must be greater than zero.");
        } else if (amount > balance) {
            System.out.println("Error: Insufficient funds. Available balance: ₹" + balance);
        } else {
            balance -= amount;
            System.out.println("Successfully withdrew ₹" + amount + ". Remaining balance: ₹" + balance);
        }
    }

    public void checkBalance() {
        System.out.println("Current Balance: ₹" + balance);
    }

    public void displayDetails() {
        System.out.print("\n--- Account Details ---\n");
        displayPersonInfo();
        System.out.printf("Account Number: %s\nCurrent Balance: ₹%.2f\n-----------------------\n", accountNumber, balance);
    }
}

public class BankManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        BankAccount account = new BankAccount();
        int choice;
        boolean isAccountCreated = false;

        do {
            System.out.print("\n=== Bank Management System ===\n" +
                             "1. Create Account\n" +
                             "2. Deposit Money\n" +
                             "3. Withdraw Money\n" +
                             "4. Check Balance\n" +
                             "5. Display Account Details\n" +
                             "6. Exit\n" +
                             "Enter your choice (1-6): ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    account.createAccount(scanner);
                    isAccountCreated = true;
                    break;
                case 2:
                    if (!isAccountCreated) {
                        System.out.println("Error: Please create an account first.");
                    } else {
                        System.out.print("Enter amount to deposit: ");
                        double depositAmount = scanner.nextDouble();
                        account.deposit(depositAmount);
                    }
                    break;
                case 3:
                    if (!isAccountCreated) {
                        System.out.println("Error: Please create an account first.");
                    } else {
                        System.out.print("Enter amount to withdraw: ");
                        double withdrawAmount = scanner.nextDouble();
                        account.withdraw(withdrawAmount);
                    }
                    break;
                case 4:
                    if (!isAccountCreated) {
                        System.out.println("Error: Please create an account first.");
                    } else {
                        account.checkBalance();
                    }
                    break;
                case 5:
                    if (!isAccountCreated) {
                        System.out.println("Error: Please create an account first.");
                    } else {
                        account.displayDetails();
                    }
                    break;
                case 6:
                    System.out.println("Thank you for using the Bank Management System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid Choice! Please enter a number between 1 and 6.");
            }
        } while (choice != 6);

        scanner.close();
    }
}
