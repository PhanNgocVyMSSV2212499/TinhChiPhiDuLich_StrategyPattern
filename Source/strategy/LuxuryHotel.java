package strategy;

public class LuxuryHotel implements AccommodationStrategy {
    private static final double COST_PER_NIGHT = 800000;
    private static final double GROUP_DISCOUNT = 0.05;
    private static final int GROUP_THRESHOLD = 4;
    
    @Override
    public double calculateCost(int nights, int guests) {
        double baseCost = COST_PER_NIGHT * nights;
        
        if (guests >= GROUP_THRESHOLD) {
            baseCost = baseCost * (1 - GROUP_DISCOUNT);
        }
        
        return baseCost;
    }
    
    @Override
    public String getAccommodationName() {
        return "Khách sạn Cao cấp";
    }
    
    @Override
    public String getDescription() {
        return "Khách sạn 4-5 sao. View đẹp, hồ bơi, gym, spa, nhà hàng. Giảm 5% cho nhóm ≥4 người.";
    }
}
