import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

class EventReminder {

    public static void main(String[] args) {
        Event myEvent = new Event(
                "Team Meeting",
                "Discuss Q3 goals and product features",
                LocalDate.of(2025, 7, 20));

        System.out.println(myEvent.toDetailedString());
    }
}

public class Event {
    private String title;
    private String description;
    private LocalDate date;
    private boolean isCompleted;

    public Event(String title, String description, LocalDate date) {
        this.title = title;
        this.description = description;
        this.date = date;
        this.isCompleted = false;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getDate() {
        return date;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }

    public void markAsCompleted() {
        isCompleted = true;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy");
        String status = isCompleted ? "[COMPLETED]" : "[PENDING]";
        return String.format("%s %s - %s (%s)", status, title, date.format(formatter), description);
    }

    public String toDetailedString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy");
        String status = isCompleted ? "COMPLETED" : "PENDING";
        return String.format(
                "Title: %s%nDescription: %s%nDate: %s%nStatus: %s%n",
                title, description, date.format(formatter), status);
    }
}
