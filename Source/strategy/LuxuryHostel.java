package strategy;

public class LuxuryHostel implements AccommodationStrategy {
    private static final double COST_PER_NIGHT = 250000;
    
    @Override
    public double calculateCost(int nights, int guests) {
        return COST_PER_NIGHT * nights;
    }
    
    @Override
    public String getAccommodationName() {
        return "Nhà nghỉ Cao cấp";
    }
    
    @Override
    public String getDescription() {
        return "Phòng rộng rãi, điều hòa, TV, minibar. Bao gồm ăn sáng.";
    }
}
