package helpdesk;
import java.util.ArrayList;
import java.util.List;

public class HelpdeskService {
    private List<Ticket> tickets = new ArrayList<>();

    public Ticket openTicket(int id, String subject, String desc, String priority, Category category) {
        Ticket t = new Ticket(id, subject, desc, priority, category);
        tickets.add(t);
        System.out.println("Ticket created: " + t);
        return t;
    }

    public void changeTicketStatus(Ticket t, String status) {
        t.changeStatus(status);
        System.out.println("Status updated: " + t);
    }

    public void listTickets() {
        for (Ticket t : tickets) {
            System.out.println(t);
        }
    }
}

