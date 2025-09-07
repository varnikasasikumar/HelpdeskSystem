package helpdesk;

public class Agent extends User {
    private int workloadLimit;
    private int assignedTickets;

    public Agent(int id, String name, String email, int workloadLimit) {
        super(id, name, email, "Agent");
        this.workloadLimit = workloadLimit;
        this.assignedTickets = 0;
    }

    public boolean canTakeTicket() {
        return assignedTickets < workloadLimit;
    }

    public void assignTicket() {
        assignedTickets++;
    }

    public void display() {
        System.out.println("Agent: " + id + " | " + name + " | Tickets: " + assignedTickets);
    }
}
