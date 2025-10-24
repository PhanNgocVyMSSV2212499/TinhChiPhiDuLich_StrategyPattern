package strategy;

public interface TravelStrategy {
    double calculateCost(double distance, int passengers);
    String getVehicleName();
}
