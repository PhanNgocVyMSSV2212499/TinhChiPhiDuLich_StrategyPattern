package strategy;

public class BudgetHostel implements AccommodationStrategy {
    private static final double COST_PER_NIGHT = 100000;
    
    @Override
    public double calculateCost(int nights, int guests) {
        return COST_PER_NIGHT * nights;
    }
    
    @Override
    public String getAccommodationName() {
        return "Nhà nghỉ Bình dân";
    }
    
    @Override
    public String getDescription() {
        return "Phòng đơn giản, sạch sẽ. Wi-Fi miễn phí.";
    }
}
