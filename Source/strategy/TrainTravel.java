package strategy;

public class TrainTravel implements TravelStrategy {
    private static final double COST_PER_KM = 8000;
    private static final int GROUP_SIZE_THRESHOLD = 4;
    private static final double GROUP_DISCOUNT = 0.1;
    
    @Override
    public double calculateCost(double distance, int passengers) {
        double baseCost = distance * COST_PER_KM * passengers;
        
        if (passengers >= GROUP_SIZE_THRESHOLD) {
            baseCost = baseCost * (1 - GROUP_DISCOUNT);
        }
        
        return baseCost;
    }
    
    @Override
    public String getVehicleName() {
        return "Tàu hỏa (Train)";
    }
}
