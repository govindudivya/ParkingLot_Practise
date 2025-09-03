public class Ticket {
    String ticketId;
    String vehiceNum;
    int vehicleType;
    String spotId;

    public String getTicketId() {
        return ticketId;
    }

    public String getVehiceNum() {
        return vehiceNum;
    }

    public int getVehicleType() {
        return vehicleType;
    }

    public String getSpotId() {
        return spotId;
    }

    public long getStartTime() {
        return startTime;
    }

    long startTime;

    public Ticket(String ticketId, String vehiceNum, int vehicleType, String spotId) {
        this.ticketId = ticketId;
        this.vehiceNum = vehiceNum;
        this.vehicleType = vehicleType;
        this.spotId = spotId;
        this.startTime = System.currentTimeMillis();
    }
}
