public class ParkingSpot {
    int number;
    int vehicleType;
    boolean isOccupied;

    public ParkingSpot(int number, int vehicleType, boolean isOccupied) {
        this.number = number;
        this.vehicleType = vehicleType;
        this.isOccupied = isOccupied;
    }
    public boolean occupy(){
        isOccupied = true;
        return isOccupied;
    }
    public boolean unOccupy(){
        isOccupied = false;
        return isOccupied;
    }
}
