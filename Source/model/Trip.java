package model;

import strategy.TravelStrategy;
import strategy.AccommodationStrategy;

public class Trip {
    private double distance;
    private int passengers;
    private int nights;
    private TravelStrategy travelStrategy;
    private AccommodationStrategy accommodationStrategy;
    
    public Trip(double distance, int passengers) {
        this.distance = distance;
        this.passengers = passengers;
        this.nights = 0;
    }
    
    public Trip(double distance, int passengers, int nights) {
        this.distance = distance;
        this.passengers = passengers;
        this.nights = nights;
    }
    
    public void setTravelStrategy(TravelStrategy strategy) {
        this.travelStrategy = strategy;
    }
    
    public void setAccommodationStrategy(AccommodationStrategy strategy) {
        this.accommodationStrategy = strategy;
    }
    
    public double calculateTravelCost() {
        if (travelStrategy == null) {
            throw new IllegalStateException("Chưa chọn phương tiện di chuyển!");
        }
        return travelStrategy.calculateCost(distance, passengers);
    }
    
    public double calculateAccommodationCost() {
        if (accommodationStrategy == null) {
            return 0;
        }
        return accommodationStrategy.calculateCost(nights, passengers);
    }
    
    public double calculateTotalCost() {
        double travelCost = (travelStrategy != null) ? calculateTravelCost() : 0;
        double accommodationCost = calculateAccommodationCost();
        return travelCost + accommodationCost;
    }
    
    public double calculateCost() {
        return calculateTravelCost();
    }
    
    public void displayTripInfo() {
        if (travelStrategy == null) {
            System.out.println("❌ Chưa chọn phương tiện di chuyển!");
            return;
        }
        
        System.out.println("\n╔═══════════════════════════════════════════════════════╗");
        System.out.println("║          THÔNG TIN CHUYẾN ĐI DU LỊCH                 ║");
        System.out.println("╠═══════════════════════════════════════════════════════╣");
        System.out.printf("║ Phương tiện      : %-32s║%n", travelStrategy.getVehicleName());
        System.out.printf("║ Khoảng cách      : %-20.2f km           ║%n", distance);
        System.out.printf("║ Số hành khách    : %-20d người        ║%n", passengers);
        System.out.printf("║ Chi phí di chuyển: %-20.2f VNĐ         ║%n", calculateTravelCost());
        
        if (accommodationStrategy != null && nights > 0) {
            System.out.println("║                                                       ║");
            System.out.printf("║ Chỗ ở            : %-32s║%n", accommodationStrategy.getAccommodationName());
            System.out.printf("║ Số đêm           : %-20d đêm          ║%n", nights);
            System.out.printf("║ Chi phí chỗ ở    : %-20.2f VNĐ         ║%n", calculateAccommodationCost());
            System.out.println("║                                                       ║");
            System.out.println("╠═══════════════════════════════════════════════════════╣");
            System.out.printf("║ 💰 TỔNG CHI PHÍ  : %-20.2f VNĐ         ║%n", calculateTotalCost());
        } else {
            System.out.printf("║ Tổng chi phí     : %-20.2f VNĐ         ║%n", calculateTravelCost());
        }
        
        System.out.println("╚═══════════════════════════════════════════════════════╝");
    }
    
    public double getDistance() {
        return distance;
    }
    
    public int getPassengers() {
        return passengers;
    }
    
    public int getNights() {
        return nights;
    }
    
    public TravelStrategy getTravelStrategy() {
        return travelStrategy;
    }
    
    public AccommodationStrategy getAccommodationStrategy() {
        return accommodationStrategy;
    }
    
    public void setDistance(double distance) {
        this.distance = distance;
    }
    
    public void setPassengers(int passengers) {
        this.passengers = passengers;
    }
    
    public void setNights(int nights) {
        this.nights = nights;
    }
}
