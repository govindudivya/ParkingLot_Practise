public class NearestParkingStrategy implements ParkingStrategy{
    @Override
    public String park(ParkFloor[] floors, int vehicleType) {

        for(ParkFloor floor:floors){
            String spotid = floor.park(vehicleType);
            if(!spotid.isEmpty()) return spotid;
        }

        return "";
    }
}
