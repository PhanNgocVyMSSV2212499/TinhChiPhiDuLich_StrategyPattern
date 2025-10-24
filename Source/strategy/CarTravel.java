package strategy;

public class CarTravel implements TravelStrategy {
    private static final double COST_PER_KM = 5000;
    private static final double FUEL_SURCHARGE = 100000;
    
    @Override
    public double calculateCost(double distance, int passengers) {
        return distance * COST_PER_KM + FUEL_SURCHARGE;
    }
    
    @Override
    public String getVehicleName() {
        return "Xe hơi (Car)";
    }
}
