import java.util.ArrayList;
import java.util.List;

public class Solution implements Q07ParkingLotInterface{
    private  ParkFloor[] floors;
    Helper07 helper;
    private int vehicleTypes[]={2, 4};
    private SearchManager searchManager = new SearchManager();
    private ParkManager parkManager = new ParkManager();
    private TicketManager ticketManager = new TicketManager();
    @Override
    public void init(Helper07 helper, List<List<Integer>> parking) {
        this.helper = helper;

        floors = new ParkFloor[parking.size()];

        for(int i=0;i<parking.size();i++){
            floors[i]= new ParkFloor(i,parking.get(i),vehicleTypes);
        }

    }

    @Override
    public String park(int vehicleType, String vehicleNumber, String ticketId, int parkingStrategy) {
        String spotId = "";
        if(parkingStrategy==0){
            spotId = parkManager.park(floors, vehicleType, new NearestParkingStrategy());
        }
        else{
            spotId = parkManager.park(floors,vehicleType,new MostFreeSpotsParkingStrategy());
        }
        if(!spotId.isEmpty()) {
            Ticket t = new Ticket(ticketId,vehicleNumber,vehicleType,spotId);
            ticketManager.addTicket(t);
            searchManager.index(spotId,vehicleNumber,ticketId);
        }
        return spotId;
    }

    @Override
    public boolean removeVehicle(String spotId) {
        /***
        String[] d = spotId.split("-");
        int ind =Integer.parseInt(d[0]);
        int row = Integer.parseInt(d[1]);
        int col = Integer.parseInt(d[2]);
        return floors[ind].removeVehicle(row,col);
        return false;***/
        if(spotId.isEmpty()) return false;
        String[] d = spotId.split("-");
        int floor =Integer.parseInt(d[0]);
        int ind = Integer.parseInt(d[1]);
        Ticket t = ticketManager.getBySpot(spotId);
        if(t!=null){
            double amt = PriceManager.calculateCharge(t);
            System.out.println(amt);
            ticketManager.removeTicket(spotId);
        }

        return floors[floor].removeVehicle(ind-1);

    }

    @Override
    public String searchVehicle(String query) {

        return searchManager.search(query);

    }

    @Override
    public int getFreeSpotsCount(int floor, int vehicleType) {

        return floors[floor].getFreeSpotsCount(vehicleType);
    }
}
