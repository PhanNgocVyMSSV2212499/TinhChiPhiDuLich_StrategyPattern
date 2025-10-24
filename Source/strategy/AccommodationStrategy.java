package strategy;

public interface AccommodationStrategy {
    double calculateCost(int nights, int guests);
    String getAccommodationName();
    String getDescription();
}
