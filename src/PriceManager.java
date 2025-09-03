public class PriceManager {
    public static double calculateCharge(Ticket t){
        long millis = System.currentTimeMillis()-t.getStartTime();
        double rate = PriceFactory.getStrategy(t.vehicleType).calculateFees();
        long hours = Math.max(1,(millis/(1000*60*60)));
        return hours*rate;
    }
}
