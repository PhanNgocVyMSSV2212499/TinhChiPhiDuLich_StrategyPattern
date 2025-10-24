package strategy;

public class AirplaneTravel implements TravelStrategy {
    private static final double COST_PER_KM = 20000;
    private static final double AIRPORT_TAX = 500000;
    
    @Override
    public double calculateCost(double distance, int passengers) {
        return (distance * COST_PER_KM + AIRPORT_TAX) * passengers;
    }
    
    @Override
    public String getVehicleName() {
        return "Máy bay (Airplane)";
    }
}
