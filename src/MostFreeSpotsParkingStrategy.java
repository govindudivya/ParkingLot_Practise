public class MostFreeSpotsParkingStrategy implements ParkingStrategy{
    @Override
    public String park(ParkFloor[] floors, int vehicleType) {
        int index = 0;
        int max=0;
        for(int i=0;i<floors.length;i++){
            int count = floors[i].getFreeSpotsCount(vehicleType);
            if(count>max){
                max = count;
                index = i;
            }
        }
        if(index>=0){
            String spotid = floors[index].park(vehicleType);
            return spotid;
        }
        return "";
    }
}
