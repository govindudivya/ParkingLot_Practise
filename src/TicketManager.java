import java.util.HashMap;
import java.util.Map;

public class TicketManager {
    private final Map<String, Ticket> ticketByVehicleNumber = new HashMap<>();
    private final Map<String, Ticket> ticketByTicketId = new HashMap<>();
    private final Map<String, Ticket> ticketBySpotId = new HashMap<>();

    public void addTicket(Ticket ticket) {
        ticketByVehicleNumber.put(ticket.getVehiceNum(), ticket);
        ticketByTicketId.put(ticket.getTicketId(), ticket);
        ticketBySpotId.put(ticket.getSpotId(), ticket);
    }

    public Ticket getByVehicle(String vehicleNumber) {
        return ticketByVehicleNumber.get(vehicleNumber);
    }

    public Ticket getByTicketId(String id) {
        return ticketByTicketId.get(id);
    }

    public Ticket getBySpot(String spotId) {

        return ticketBySpotId.get(spotId);
    }

    public void removeTicket(String spotId) {
        Ticket ticket = ticketBySpotId.remove(spotId);
        if (ticket != null) {
            ticketByVehicleNumber.remove(ticket.getVehiceNum());
            ticketByTicketId.remove(ticket.getTicketId());
        }
    }
}
