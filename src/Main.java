import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static HashTable registry = new HashTable(10);
    private static PasswordAnalyzer analyzer = new PasswordAnalyzer();

    public static void main(String[] args) {
        int choice;

        do {
            showMenu();
            choice = readInteger("Enter your choice: ");

            switch (choice) {
                case 1:
                    addPassword();
                    break;
                case 2:
                    searchPassword();
                    break;
                case 3:
                    searchUser();
                    break;
                case 4:
                    analyzeOnly();
                    break;
                case 5:
                    deletePassword();
                    break;
                case 6:
                    registry.displayAllPasswords();
                    break;
                case 7:
                    registry.displayStatistics();
                    break;
                case 0:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 0);
    }

    private static void showMenu() {
        System.out.println("\n====================================");
        System.out.println(" UNIQUE PASSWORD REGISTRY & ANALYZER");
        System.out.println("====================================");
        System.out.println("1. Add new password");
        System.out.println("2. Search password uniqueness");
        System.out.println("3. Search user record");
        System.out.println("4. Analyze password strength only");
        System.out.println("5. Delete user record");
        System.out.println("6. Display all records");
        System.out.println("7. Display registry statistics");
        System.out.println("0. Exit");
    }

    private static void addPassword() {

        String username;

        while (true) {
            System.out.print("Enter username: ");
            username = scanner.nextLine();

            if (!username.trim().isEmpty()) {
            break;
            }

            System.out.println("Username cannot be empty.");
        }


        String password;

        while (true) {
            System.out.print("Enter password: ");
            password = scanner.nextLine();

            if (!password.trim().isEmpty()) {
                break;
            }

            System.out.println("Password cannot be empty.");
        }

    
        boolean added = registry.addPassword(username, password);

        if (added) {
            System.out.println("Password added successfully. It is unique.");
            analyzer.analyzePassword(password);
        } else {
            System.out.println("This password already exists. Duplicate passwords are not allowed.");
        }
    }

    private static void searchPassword() {
        System.out.print("Enter password to check: ");
        String password = scanner.nextLine();

        if (registry.searchByPassword(password)) {
            System.out.println("Password exists in the registry. It is NOT unique.");
        } else {
            System.out.println("Password does not exist in the registry. It is unique.");
        }
    }

    private static void searchUser() {
        System.out.print("Enter username to search: ");
        String username = scanner.nextLine();

        PasswordEntry entry = registry.searchByUsername(username);

        if (entry == null) {
            System.out.println("User record not found.");
        } else {
            System.out.println("Record found:");
            System.out.println(entry);
        }
    }

    private static void analyzeOnly() {
        System.out.print("Enter password to analyze: ");
        String password = scanner.nextLine();
        analyzer.analyzePassword(password);
    }

    private static void deletePassword() {
        System.out.print("Enter username to delete: ");
        String username = scanner.nextLine();

        if (registry.deleteByUsername(username)) {
            System.out.println("User record deleted successfully.");
        } else {
            System.out.println("User record not found.");
        }
    }

    private static int readInteger(String message) {
        while (true) {
            try {
                System.out.print(message);
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
