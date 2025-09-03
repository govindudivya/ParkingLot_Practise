import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParkFloor {
    private int floor,row,col;
    //private Integer[][] parking;
    //private boolean[][] reserved;
    private final Map<Integer,Integer> freeSpotsCount = new HashMap<>();
    List<ParkingSpot> spots = new ArrayList<>();

    public ParkFloor(int floor, List<Integer> spot,int[] vehicle_types) {
        this.floor = floor;
        //this.parking = parking;
        //this.row = parking.length;
        //this.col = parking[0].length;
        //this.reserved = new boolean[row][col];
        /***
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                int type = parking[i][j];
                if(type!=0)
                    freeSpotsCount.put(type,freeSpotsCount.getOrDefault(type,0)+1);
            }
        }***/
        for(int i=0;i<spot.size();i++) {
            int type = spot.get(i);
            spots.add(new ParkingSpot(i+1,type,false));
            freeSpotsCount.put(type,freeSpotsCount.getOrDefault(type,0)+1);
        }

    }
    public String park(int vehicle_type){
        if(freeSpotsCount.get(vehicle_type)<=0) return "";
        for(int i=0;i<spots.size();i++){
            if(spots.get(i).vehicleType== vehicle_type && !spots.get(i).isOccupied){
                spots.get(i).occupy();
                freeSpotsCount.put(vehicle_type,freeSpotsCount.get(vehicle_type)-1);
                return floor+"-"+(i+1);
            }
        }
        return "";
    }
    /***
    public String park(int vehicle_type){
        if(freeSpotsCount.get(vehicle_type)<=0) return "";

        int number = 0;//3
        if(floor>=1)
            number = row*col*floor;

        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                number+=1;
                if(vehicle_type == parking[i][j] && !reserved[i][j]){
                    freeSpotsCount.put(vehicle_type,freeSpotsCount.get(vehicle_type)-1);
                    reserved[i][j] = true;
                    return floor+"-"+number;
                }
            }
        }
        return "";
    }***/
    public boolean removeVehicle(int ind){
        //int type = parking[row][col];
        if(ind<0) return false;
        int type = spots.get(ind).vehicleType;
        if(type==0 || !spots.get(ind).isOccupied) return false;
        spots.get(ind).unOccupy();
        freeSpotsCount.put(type,freeSpotsCount.get(type)+1);
        return true;
    }
    /***
    public boolean removeVehicle(int row, int col){
        int type = parking[row][col];
        if(type==0 || !reserved[row][col]) return false;
        reserved[row][col] = false;
        freeSpotsCount.put(type,freeSpotsCount.get(type)+1);
        return true;
    }***/
    public int getFreeSpotsCount(int vehicle_type){
        if(freeSpotsCount.containsKey(vehicle_type))
            return freeSpotsCount.get(vehicle_type);
        return 0;
    }
}
