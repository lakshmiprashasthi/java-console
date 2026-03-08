import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ReminderManager {
    private ArrayList<Event> events;
   
    public ReminderManager() {
        this.events = new ArrayList<>();
    }
   
    public boolean addEvent(String title, String description, LocalDate date) {
        try {
            Event newEvent = new Event(title, description, date);
            events.add(newEvent);
            return true;
        } catch (Exception e) {
            System.err.println("Error adding event: " + e.getMessage());
            return false;
        }
    }
   
    public void viewEvents() {
        if (events.isEmpty()) {
            System.out.println("\n=== NO EVENTS FOUND ===");
            System.out.println("You haven't added any events yet. Use option 1 to add your first event!");
            return;
        }
        
        System.out.println("\n=== ALL EVENTS ===");
        for (int i = 0; i < events.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, events.get(i).toString());
        }
        System.out.println("==================");
    }
    
    public void showOccurredEvents() {
        List<Event> completedEvents = events.stream()
                                          .filter(Event::isCompleted)
                                          .collect(Collectors.toList());
        
        if (completedEvents.isEmpty()) {
            System.out.println("\n=== NO COMPLETED EVENTS ===");
            System.out.println("You haven't completed any events yet.");
            return;
        }
        
        System.out.println("\n=== COMPLETED EVENTS ===");
        int index = 1;
        for (Event event : completedEvents) {
            System.out.printf("%d. %s%n", index++, event.toString());
        }
        System.out.println("========================");
    }
   
    public boolean markAsCompleted(int index) {
        if (!isValidIndex(index)) {
            System.err.println("Error: Invalid event number. Please enter a number between 1 and " + events.size());
            return false;
        }
        
        Event event = events.get(index - 1);
        if (event.isCompleted()) {
            System.out.println("Event '" + event.getTitle() + "' is already completed!");
            return false;
        }
        
        event.markAsCompleted();
        System.out.println("Event '" + event.getTitle() + "' has been marked as completed!");
        return true;
    }
    
    public boolean removeEvent(int index) {
        if (!isValidIndex(index)) {
            System.err.println("Error: Invalid event number. Please enter a number between 1 and " + events.size());
            return false;
        }
        
        Event removedEvent = events.remove(index - 1);
        System.out.println("Event '" + removedEvent.getTitle() + "' has been removed successfully!");
        return true;
    }
    
    public int getEventCount() {
        return events.size();
    }
    
    public int getCompletedEventCount() {
        return (int) events.stream().filter(Event::isCompleted).count();
    }
   
    public int getPendingEventCount() {
        return (int) events.stream().filter(event -> !event.isCompleted()).count();
    }
  
    public void displayStatistics() {
        System.out.println("\n=== EVENT STATISTICS ===");
        System.out.println("Total Events: " + getEventCount());
        System.out.println("Completed Events: " + getCompletedEventCount());
        System.out.println("Pending Events: " + getPendingEventCount());
        System.out.println("========================");
    }
  
    private boolean isValidIndex(int index) {
        return index >= 1 && index <= events.size();
    }
  
    public boolean hasEvents() {
        return !events.isEmpty();
    }
}