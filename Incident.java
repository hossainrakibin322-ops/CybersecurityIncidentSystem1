package cybersecurity;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public abstract class Incident {
    public static final String OPEN = "Open";
    public static final String INVESTIGATING = "Investigating";
    public static final String CLOSED = "Closed";

    private static int counter = 1000;
    private final int id;
    private final String title;
    private final int affectedSystems;
    private String status;
    private String assignedTo;
    private final List<String> history;

    public Incident(String title, int affectedSystems) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Incident title cannot be empty.");
        }
        if (affectedSystems < 1) {
            throw new IllegalArgumentException("Affected systems must be at least 1.");
        }
        this.id = ++counter;
        this.title = title.trim();
        this.affectedSystems = affectedSystems;
        this.status = OPEN;
        this.assignedTo = "Unassigned";
        this.history = new ArrayList<>();
        addHistory("Incident created.");
    }

    public abstract String getCategory();
    public abstract int getBaseSeverity();
    public abstract String getRecommendedAction();

    public int getSeverityScore() {
        return Math.min(10, Math.max(1, getBaseSeverity() + (affectedSystems / 5)));
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getAffectedSystems() {
        return affectedSystems;
    }

    public String getStatus() {
        return status;
    }

    public String getAssignedTo() {
        return assignedTo;
    }

    public void assignTo(String analystName) {
        if (analystName == null || analystName.trim().isEmpty()) {
            throw new IllegalArgumentException("Analyst name cannot be empty.");
        }
        this.assignedTo = analystName.trim();
        addHistory("Assigned to " + this.assignedTo + ".");
    }

    public void updateStatus(String newStatus) {
        if (!OPEN.equals(newStatus) && !INVESTIGATING.equals(newStatus) && !CLOSED.equals(newStatus)) {
            throw new IllegalArgumentException("Invalid incident status.");
        }
        this.status = newStatus;
        addHistory("Status changed to " + newStatus + ".");
    }

    private void addHistory(String entry) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        history.add(timestamp + " - " + entry);
    }

    public String generateReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n--- INCIDENT REPORT ---\n");
        sb.append("ID: ").append(id).append('\n');
        sb.append("Title: ").append(title).append('\n');
        sb.append("Category: ").append(getCategory()).append('\n');
        sb.append("Affected systems: ").append(affectedSystems).append('\n');
        sb.append("Severity: ").append(getSeverityScore()).append("/10\n");
        sb.append("Status: ").append(status).append('\n');
        sb.append("Assigned to: ").append(assignedTo).append('\n');
        sb.append("Recommended action: ").append(getRecommendedAction()).append('\n');
        sb.append("History:\n");
        for (String h : history) {
            sb.append("  - ").append(h).append('\n');
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return "#" + id + " | " + getCategory() + " | " + title + " | Severity: "
                + getSeverityScore() + "/10 | Status: " + status + " | Assigned: " + assignedTo;
    }
}
