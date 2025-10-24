package strategy;

public class BudgetHotel implements AccommodationStrategy {
    private static final double COST_PER_NIGHT = 300000;
    
    @Override
    public double calculateCost(int nights, int guests) {
        return COST_PER_NIGHT * nights;
    }
    
    @Override
    public String getAccommodationName() {
        return "Khách sạn Bình dân";
    }
    
    @Override
    public String getDescription() {
        return "Khách sạn 2-3 sao. Đầy đủ tiện nghi, lễ tân 24/7, ăn sáng buffet.";
    }
}
