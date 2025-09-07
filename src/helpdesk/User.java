package helpdesk;
public class User {
    protected int id;
    protected String name;
    protected String email;
    protected String role; // Customer or Agent

    public User(int id, String name, String email, String role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.role = role;
    }

    // Getters & setters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getRole() { return role; }

    public void display() {
        System.out.println("User: " + id + " | " + name + " | " + role);
    }
}
