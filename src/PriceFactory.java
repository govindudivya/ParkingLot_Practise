public class PriceFactory {
    public static IPrcingStrategies getStrategy(int vehicleType){
        switch (vehicleType){
            case 2: return new TwoWheelerPricing();
            case 4: return new FourWheelerPricing();
        }
        return null;
    }
}
