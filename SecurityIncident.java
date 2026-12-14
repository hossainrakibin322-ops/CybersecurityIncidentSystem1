package cybersecurity;

public class SecurityIncident extends Incident {
    private final String type;
    private final String details;
    private final int recordsLeaked;

    public SecurityIncident(String type, String title, int affectedSystems,
                            String details, int recordsLeaked) {
        super(title, affectedSystems);
        if (type == null || type.trim().isEmpty()) {
            throw new IllegalArgumentException("Incident type cannot be empty.");
        }
        if (recordsLeaked < 0) {
            throw new IllegalArgumentException("Records leaked cannot be negative.");
        }
        this.type = type.trim();
        this.details = details == null ? "" : details.trim();
        this.recordsLeaked = recordsLeaked;
    }

    @Override
    public String getCategory() {
        return type;
    }

    @Override
    public int getBaseSeverity() {
        switch (type.toLowerCase()) {
            case "malware":
                return 7;
            case "data breach":
                return 8;
            case "phishing":
                return 5;
            default:
                return 4;
        }
    }

    @Override
    public String getRecommendedAction() {
        switch (type.toLowerCase()) {
            case "malware":
                return "Isolate affected devices and run approved security checks.";
            case "phishing":
                return "Report the suspicious message and reset affected credentials.";
            case "data breach":
                return "Restrict access, preserve evidence, and notify the security team.";
            default:
                return "Investigate the event and follow the organization's security policy.";
        }
    }

    public String getDetails() {
        return details;
    }

    public int getRecordsLeaked() {
        return recordsLeaked;
    }

    @Override
    public String generateReport() {
        return super.generateReport()
                + "Details: " + details + '\n'
                + "Records affected/leaked (reported): " + recordsLeaked + '\n';
    }
}
