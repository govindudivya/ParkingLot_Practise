import java.util.HashMap;
import java.util.Map;

public class SearchManager {
    private final Map<String, String> cache = new HashMap<>();

    public String search(String query){
        return cache.getOrDefault(query,"");
    }
    public void index(String spotId,String vehicleNumber,String ticketId){
        cache.put(vehicleNumber,spotId);
        cache.put(ticketId,spotId);
    }
}
