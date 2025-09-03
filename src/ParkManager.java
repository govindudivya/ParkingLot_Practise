public class ParkManager {

    private ParkingStrategy strategy;

    String park(ParkFloor[] floor,int vehicle_type,ParkingStrategy strategy){
        this.strategy = strategy;
        return strategy.park(floor,vehicle_type);
    }
}
