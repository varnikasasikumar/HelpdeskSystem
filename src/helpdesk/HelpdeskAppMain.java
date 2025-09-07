package helpdesk;
public class HelpdeskAppMain {
    public static void main(String[] args) {
        HelpdeskService service = new HelpdeskService();
        Category hardware = new Category(1, "Hardware", 48, "Escalate to Level2");
        Category software = new Category(2, "Software", 24, "Escalate to Level3");

        User customer1 = new User(101, "Varnika", "varnika@example.com", "Customer");
        Agent agent1 = new Agent(201, "Varshini", "varshini@example.com", 2);
        Agent agent2 = new Agent(202, "Nandhini", "nandhu@example.com", 1);

        Ticket t1 = service.openTicket(1, "Laptop issue", "System not booting", "High", hardware);
        Ticket t2 = service.openTicket(2, "App crash", "Login module failing", "Medium", software);

        t1.assignAgent(agent1);
        t2.assignAgent(agent2);

        service.changeTicketStatus(t1, "OPEN");
        service.changeTicketStatus(t1, "PENDING");
        service.changeTicketStatus(t1, "RESOLVED");
        service.changeTicketStatus(t1, "CLOSED");

 
        System.out.println("\n--- All Tickets ---");
        service.listTickets();
    }
}

