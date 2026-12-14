package cybersecurity;

import java.util.Scanner;

public class Main {
    private static final Scanner input = new Scanner(System.in);
    private static final IncidentManager manager = new IncidentManager();
    private static final Admin admin = new Admin("Rakib");
    private static final Analyst analyst = new Analyst("Rafi");

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println(" CYBERSECURITY INCIDENT MANAGEMENT SYSTEM");
        System.out.println("==========================================");
        System.out.println("Logged in as: " + admin);

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter choice: ");

            try {
                switch (choice) {
                    case 1:
                        createIncident();
                        break;
                    case 2:
                        manager.showAllIncidents();
                        break;
                    case 3:
                        assignIncident();
                        break;
                    case 4:
                        updateStatus();
                        break;
                    case 5:
                        showReport();
                        break;
                    case 6:
                        deleteIncident();
                        break;
                    case 7:
                        System.out.println(admin);
                        System.out.println(analyst);
                        break;
                    case 0:
                        running = false;
                        System.out.println("Thank you for using the system.");
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (IllegalArgumentException | SecurityException e) {
                System.out.println("Error: " + e.getMessage());
            }
            System.out.println();
        }
        input.close();
    }

    private static void printMenu() {
        System.out.println("\n----------- MAIN MENU -----------");
        System.out.println("1. Create incident");
        System.out.println("2. View all incidents");
        System.out.println("3. Assign incident to analyst");
        System.out.println("4. Update incident status");
        System.out.println("5. Generate incident report");
        System.out.println("6. Delete incident");
        System.out.println("7. View system users");
        System.out.println("0. Exit");
    }

    private static void createIncident() {
        System.out.println("\nIncident type: 1. Malware  2. Phishing  3. Data Breach");
        int typeChoice = readInt("Choose type: ");
        String type;
        switch (typeChoice) {
            case 1: type = "Malware"; break;
            case 2: type = "Phishing"; break;
            case 3: type = "Data Breach"; break;
            default:
                System.out.println("Invalid incident type.");
                return;
        }

        System.out.print("Incident title: ");
        String title = input.nextLine();
        int systems = readInt("Number of affected systems: ");
        System.out.print("Short details: ");
        String details = input.nextLine();
        int records = readInt("Number of records affected (enter 0 if unknown/not applicable): ");

        SecurityIncident incident = new SecurityIncident(type, title, systems, details, records);
        manager.addIncident(incident, admin);
    }

    private static void assignIncident() {
        int id = readInt("Enter incident ID: ");
        manager.assignIncident(id, analyst.getName(), admin);
    }

    private static void updateStatus() {
        int id = readInt("Enter incident ID: ");
        System.out.println("1. Open  2. Investigating  3. Closed");
        int statusChoice = readInt("Choose status: ");
        String status;
        switch (statusChoice) {
            case 1: status = Incident.OPEN; break;
            case 2: status = Incident.INVESTIGATING; break;
            case 3: status = Incident.CLOSED; break;
            default:
                System.out.println("Invalid status.");
                return;
        }
        manager.changeStatus(id, status, analyst);
    }

    private static void showReport() {
        int id = readInt("Enter incident ID: ");
        manager.showReport(id);
    }

    private static void deleteIncident() {
        int id = readInt("Enter incident ID: ");
        manager.deleteIncident(id, admin);
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine();
            try {
                return Integer.parseInt(value.trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
