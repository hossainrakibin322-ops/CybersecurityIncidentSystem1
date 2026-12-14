package cybersecurity;

public abstract class User {
    private final int id;
    private String name;
    private static int counter = 100;

    public User(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.id = ++counter;
        this.name = name.trim();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    public abstract String getRole();

    public abstract boolean canManageIncidents();

    @Override
    public String toString() {
        return getRole() + " | ID: " + id + " | Name: " + name;
    }
}

class Admin extends User {
    public Admin(String name) {
        super(name);
    }

    @Override
    public String getRole() {
        return "Admin";
    }

    @Override
    public boolean canManageIncidents() {
        return true;
    }
}

class Analyst extends User {
    public Analyst(String name) {
        super(name);
    }

    @Override
    public String getRole() {
        return "Analyst";
    }

    @Override
    public boolean canManageIncidents() {
        return false;
    }
}
