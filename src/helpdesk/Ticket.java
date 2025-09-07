package helpdesk;
public class Ticket {
    private int ticketId;
    private String subject;
    private String description;
    private String priority;
    private String status;
    private Agent assignee;
    private Category category;

    public Ticket(int ticketId, String subject, String description, String priority, Category category) {
        this.ticketId = ticketId;
        this.subject = subject;
        this.description = description;
        this.priority = priority;
        this.status = "NEW";
        this.category = category;
    }

    public void assignAgent(Agent agent) {
        if (agent.canTakeTicket()) {
            this.assignee = agent;
            agent.assignTicket();
            System.out.println("Ticket " + ticketId + " assigned to " + agent.getName());
        } else {
            System.out.println("Agent " + agent.getName() + " has reached workload limit.");
        }
    }

    public void changeStatus(String newStatus) {
        this.status = newStatus;
    }


    public String toString() {
        return "TicketID: " + ticketId + " | Subject: " + subject +
               " | Status: " + status + " | Priority: " + priority +
               " | Category: " + category.getName() +
               " | Assignee: " + (assignee != null ? assignee.getName() : "Unassigned");
    }
}
