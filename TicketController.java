
package mainapp;

import java.util.ArrayList;
import java.util.List;

class TicketController {
    private List<Ticket> tickets;

    public TicketController() {
        this.tickets = new ArrayList<>();
    }

    public void addTicket(Ticket ticket) {
        tickets.add(ticket);
    }

    public void updateTicket(String number, Ticket updatedTicket) {
        for (int i = 0; i < tickets.size(); i++) {
            if (tickets.get(i).getNumber().equals(number)) {
                tickets.set(i, updatedTicket);
                return;
            }
        }
    }

    public void deleteTicket(String number) {
        tickets.removeIf(ticket -> ticket.getNumber().equals(number));
    }

    public Ticket searchTicket(String number) {
        for (Ticket ticket : tickets) {
            if (ticket.getNumber().equals(number)) {
                return ticket;
            }
        }
        return null;
    }

    public List<Ticket> getAllTickets() {
        return tickets;
    }
}
