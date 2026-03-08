import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Executor {
    private ReminderManager reminderManager;
    private Scanner scanner;
    private DateTimeFormatter dateFormatter;
   
    public Executor() {
        this.reminderManager = new ReminderManager();
        this.scanner = new Scanner(System.in);
        this.dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    }
    
    public static void main(String[] args) {
        Executor executor = new Executor();
        executor.run();
    }
    
    public void run() {
        displayWelcomeMessage();
        
        while (true) {
            displayMenu();
            int choice = getUserChoice();
            
            switch (choice) {
                case 1:
                    addEvent();
                    break;
                case 2:
                    reminderManager.viewEvents();
                    break;
                case 3:
                    reminderManager.showOccurredEvents();
                    break;
                case 4:
                    markEventAsCompleted();
                    break;
                case 5:
                    removeEvent();
                    break;
                case 6:
                    reminderManager.displayStatistics();
                    break;
                case 7:
                    exitApplication();
                    return;
                default:
                    System.err.println("Invalid choice! Please enter a number between 1 and 7.");
            }
            
            pauseForUser();
        }
    }
    
    private void displayWelcomeMessage() {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║       EVENT REMINDER SYSTEM         ║");
        System.out.println("║     Personal Event Management       ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.println();
        System.out.println("Welcome! This application helps you manage your personal events.");
        System.out.println("You can add, view, complete, and delete events easily.");
        System.out.println();
    }

    private void displayMenu() {
        System.out.println("\n┌─────────────────────────────────────┐");
        System.out.println("│              MAIN MENU              │");
        System.out.println("├─────────────────────────────────────┤");
        System.out.println("│ 1. Add Event                        │");
        System.out.println("│ 2. View All Events                  │");
        System.out.println("│ 3. Show Completed Events            │");
        System.out.println("│ 4. Mark Event as Completed          │");
        System.out.println("│ 5. Remove Event                     │");
        System.out.println("│ 6. View Statistics                  │");
        System.out.println("│ 7. Exit                             │");
        System.out.println("└─────────────────────────────────────┘");
        System.out.print("Enter your choice (1-7): ");
    }

    private int getUserChoice() {
        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            return choice;
        } catch (NumberFormatException e) {
            return -1; // Invalid choice
        }
    }
 
    private void addEvent() {
        System.out.println("\n=== ADD NEW EVENT ===");
        
        String title = getValidInput("Enter event title: ", "Title cannot be empty!");
        
        String description = getValidInput("Enter event description: ", "Description cannot be empty!");
        
        LocalDate date = getValidDate();
        
        if (reminderManager.addEvent(title, description, date)) {
            System.out.println("✓ Event '" + title + "' has been added successfully!");
        } else {
            System.err.println("✗ Failed to add event. Please try again.");
        }
    }

    private void markEventAsCompleted() {
        if (!reminderManager.hasEvents()) {
            System.out.println("\nNo events available to mark as completed.");
            return;
        }
        
        System.out.println("\n=== MARK EVENT AS COMPLETED ===");
        reminderManager.viewEvents();
        
        System.out.print("Enter the event number to mark as completed: ");
        try {
            int eventNumber = Integer.parseInt(scanner.nextLine().trim());
            reminderManager.markAsCompleted(eventNumber);
        } catch (NumberFormatException e) {
            System.err.println("Error: Please enter a valid number.");
        }
    }

    private void removeEvent() {
        if (!reminderManager.hasEvents()) {
            System.out.println("\nNo events available to remove.");
            return;
        }
        
        System.out.println("\n=== REMOVE EVENT ===");
        reminderManager.viewEvents();
        
        System.out.print("Enter the event number to remove: ");
        try {
            int eventNumber = Integer.parseInt(scanner.nextLine().trim());
            reminderManager.removeEvent(eventNumber);
        } catch (NumberFormatException e) {
            System.err.println("Error: Please enter a valid number.");
        }
    }

    private String getValidInput(String prompt, String errorMessage) {
        String input;
        do {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.err.println(errorMessage);
            }
        } while (input.isEmpty());
        return input;
    }
   
    private LocalDate getValidDate() {
        LocalDate date = null;
        boolean validDate = false;
        
        System.out.println("Enter event date (format: YYYY-MM-DD, e.g., 2025-12-25):");
        
        while (!validDate) {
            System.out.print("Date: ");
            String dateInput = scanner.nextLine().trim();
            
            try {
                date = LocalDate.parse(dateInput, dateFormatter);
                validDate = true;
            } catch (DateTimeParseException e) {
                System.err.println("Error: Invalid date format! Please use YYYY-MM-DD format (e.g., 2025-12-25)");
            }
        }
        
        return date;
    }

    private void pauseForUser() {
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }
    
    private void exitApplication() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║            GOODBYE!                  ║");
        System.out.println("║   Thank you for using Event         ║");
        System.out.println("║        Reminder System              ║");
        System.out.println("╚══════════════════════════════════════╝");
        
        if (reminderManager.hasEvents()) {
            reminderManager.displayStatistics();
        }
        
        scanner.close();
        System.exit(0);
    }
}