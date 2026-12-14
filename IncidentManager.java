package cybersecurity;

import java.util.ArrayList;
import java.util.List;

public class IncidentManager {
    private final List<Incident> incidents;

    public IncidentManager() {
        this.incidents = new ArrayList<>();
    }

    public void addIncident(Incident incident, User user) {
        requireAdmin(user);
        incidents.add(incident);
        System.out.println("Incident added successfully. ID: " + incident.getId());
    }

    public Incident findIncident(int id) {
        for (Incident incident : incidents) {
            if (incident.getId() == id) {
                return incident;
            }
        }
        return null;
    }

    public void assignIncident(int id, String analystName, User user) {
        requireAdmin(user);
        Incident incident = findIncident(id);
        if (incident == null) {
            System.out.println("Incident not found.");
            return;
        }
        incident.assignTo(analystName);
        System.out.println("Incident assigned successfully.");
    }

    public void changeStatus(int id, String newStatus, User user) {
        if (user == null) {
            throw new IllegalArgumentException("User is required.");
        }
        Incident incident = findIncident(id);
        if (incident == null) {
            System.out.println("Incident not found.");
            return;
        }
        incident.updateStatus(newStatus);
        System.out.println("Incident status updated.");
    }

    public void deleteIncident(int id, User user) {
        requireAdmin(user);
        Incident incident = findIncident(id);
        if (incident == null) {
            System.out.println("Incident not found.");
            return;
        }
        incidents.remove(incident);
        System.out.println("Incident deleted.");
    }

    public void showAllIncidents() {
        if (incidents.isEmpty()) {
            System.out.println("No incidents recorded yet.");
            return;
        }
        for (Incident incident : incidents) {
            System.out.println(incident);
        }
    }

    public void showReport(int id) {
        Incident incident = findIncident(id);
        if (incident == null) {
            System.out.println("Incident not found.");
        } else {
            System.out.println(incident.generateReport());
        }
    }

    private void requireAdmin(User user) {
        if (user == null || !user.canManageIncidents()) {
            throw new SecurityException("Only an Admin can perform this action.");
        }
    }
}
