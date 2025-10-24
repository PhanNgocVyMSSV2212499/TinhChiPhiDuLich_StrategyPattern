import model.Trip;
import strategy.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Trip currentTrip;
    
    public static void main(String[] args) {
        displayWelcome();
        
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getChoice();
            
            switch (choice) {
                case 1:
                    calculateWithCar();
                    break;
                case 2:
                    calculateWithAirplane();
                    break;
                case 3:
                    calculateWithTrain();
                    break;
                case 4:
                    selectAccommodation();
                    break;
                case 5:
                    displayFullTripSummary();
                    break;
                case 6:
                    inputNewTrip();
                    break;
                case 7:
                    readTripsFromFile();
                    break;
                case 0:
                    running = false;
                    displayGoodbye();
                    break;
                default:
                    System.out.println("❌ Lựa chọn không hợp lệ! Vui lòng chọn lại.");
            }
        }
        
        scanner.close();
    }
    
    private static void displayWelcome() {
        System.out.println("╔═════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                             ║");
        System.out.println("║        ỨNG DỤNG TÍNH TOÁN CHI PHÍ DU LỊCH                  ║");
        System.out.println("║        TRAVEL COST ESTIMATOR                                ║");
        System.out.println("║                                                             ║");
        System.out.println("║        Sử dụng mẫu thiết kế: STRATEGY PATTERN              ║");
        System.out.println("║        MSSV: 2212499 - Phan Ngọc Vy                        ║");
        System.out.println("║                                                             ║");
        System.out.println("╚═════════════════════════════════════════════════════════════╝");
        System.out.println();
    }
    
    private static void displayMenu() {
        System.out.println("\n┌───────────────────────────────────────────────────────────┐");
        System.out.println("│                    MENU CHÍNH                             │");
        System.out.println("├───────────────────────────────────────────────────────────┤");
        System.out.println("│            CHỌN PHƯƠNG TIỆN DI CHUYỂN                     │");
        System.out.println("│  1. Tính chi phí bằng XE HƠI                             │");
        System.out.println("│  2. Tính chi phí bằng MÁY BAY                            │");
        System.out.println("│  3. Tính chi phí bằng TÀU HỎA                            │");
        System.out.println("│                                                           │");
        System.out.println("│            CHỌN CHỖ Ở & TỔNG HỢP                         │");
        System.out.println("│  4. Chọn loại chỗ ở (Nhà nghỉ/Khách sạn)                │");
        System.out.println("│  5. Xem tổng chi phí toàn chuyến đi                      │");
        System.out.println("│                                                           │");
        System.out.println("│            QUẢN LÝ CHUYẾN ĐI                             │");
        System.out.println("│  6. Nhập thông tin chuyến đi mới                         │");
        System.out.println("│  7. Đọc danh sách chuyến đi từ file                      │");
        System.out.println("│                                                           │");
        System.out.println("│  0. Thoát chương trình                                   │");
        System.out.println("└───────────────────────────────────────────────────────────┘");
        System.out.print("Nhập lựa chọn của bạn: ");
    }
    
    private static int getChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private static void inputNewTrip() {
        System.out.println("\n╔═══════════════════════════════════════════════════════╗");
        System.out.println("║          NHẬP THÔNG TIN CHUYẾN ĐI MỚI                ║");
        System.out.println("╚═══════════════════════════════════════════════════════╝");
        
        double distance = 0;
        int passengers = 0;
        
        while (true) {
            try {
                System.out.print("Nhập khoảng cách di chuyển (km): ");
                distance = Double.parseDouble(scanner.nextLine());
                if (distance <= 0) {
                    System.out.println("Lỗi: Khoảng cách phải lớn hơn 0!");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập số hợp lệ!");
            }
        }
        
        while (true) {
            try {
                System.out.print("Nhập số hành khách: ");
                passengers = Integer.parseInt(scanner.nextLine());
                if (passengers <= 0) {
                    System.out.println("Lỗi: Số hành khách phải lớn hơn 0!");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập số nguyên hợp lệ!");
            }
        }
        
        currentTrip = new Trip(distance, passengers);
        System.out.println("\nĐã lưu thông tin chuyến đi!");
        System.out.println("   Khoảng cách: " + distance + " km");
        System.out.println("   Số hành khách: " + passengers + " người");
    }
    
    private static boolean ensureTripExists() {
        if (currentTrip == null) {
            System.out.println("\nChưa có thông tin chuyến đi!");
            System.out.println("   Vui lòng chọn mục 6 để nhập thông tin chuyến đi.");
            return false;
        }
        return true;
    }
    
    private static void calculateWithCar() {
        if (!ensureTripExists()) return;
        
        currentTrip.setTravelStrategy(new CarTravel());
        currentTrip.displayTripInfo();
    }
    
    private static void calculateWithAirplane() {
        if (!ensureTripExists()) return;
        
        currentTrip.setTravelStrategy(new AirplaneTravel());
        currentTrip.displayTripInfo();
    }
    
    private static void calculateWithTrain() {
        if (!ensureTripExists()) return;
        
        currentTrip.setTravelStrategy(new TrainTravel());
        currentTrip.displayTripInfo();
    }
    
    private static void selectAccommodation() {
        if (!ensureTripExists()) return;
        
        System.out.println("\n╔═══════════════════════════════════════════════════════╗");
        System.out.println("║              CHỌN LOẠI CHỖ Ở                          ║");
        System.out.println("╚═══════════════════════════════════════════════════════╝");
        
        int nights = 0;
        while (true) {
            try {
                System.out.print("Nhập số đêm nghỉ: ");
                nights = Integer.parseInt(scanner.nextLine());
                if (nights <= 0) {
                    System.out.println("Lỗi: Số đêm phải lớn hơn 0!");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập số nguyên hợp lệ!");
            }
        }
        
        currentTrip.setNights(nights);
        
        System.out.println("\n┌───────────────────────────────────────────────────────┐");
        System.out.println("│           CHỌN LOẠI HÌNH VÀ TIÊU CHUẨN CHỖ Ở         │");
        System.out.println("├───────────────────────────────────────────────────────┤");
        System.out.println("│                    NHÀ NGHỈ                           │");
        System.out.println("│  1. Nhà nghỉ Bình dân    - 100,000 VNĐ/đêm           │");
        System.out.println("│  2. Nhà nghỉ Cao cấp     - 250,000 VNĐ/đêm           │");
        System.out.println("│                                                       │");
        System.out.println("│                   KHÁCH SẠN                           │");
        System.out.println("│  3. Khách sạn Bình dân   - 300,000 VNĐ/đêm           │");
        System.out.println("│  4. Khách sạn Cao cấp    - 800,000 VNĐ/đêm           │");
        System.out.println("│                            (Giảm 5% cho nhóm ≥4)     │");
        System.out.println("└───────────────────────────────────────────────────────┘");
        System.out.print("Chọn loại chỗ ở: ");
        
        int choice = getChoice();
        AccommodationStrategy strategy = null;
        
        switch (choice) {
            case 1:
                strategy = new BudgetHostel();
                break;
            case 2:
                strategy = new LuxuryHostel();
                break;
            case 3:
                strategy = new BudgetHotel();
                break;
            case 4:
                strategy = new LuxuryHotel();
                break;
            default:
                System.out.println("Lựa chọn không hợp lệ!");
                return;
        }
        
        currentTrip.setAccommodationStrategy(strategy);
        
        System.out.println("\nĐã chọn: " + strategy.getAccommodationName());
        System.out.println("   " + strategy.getDescription());
        System.out.println("   Số đêm: " + nights);
        System.out.printf("   Chi phí chỗ ở: %,.2f VNĐ%n", currentTrip.calculateAccommodationCost());
    }
    
    private static void displayFullTripSummary() {
        if (!ensureTripExists()) return;
        
        if (currentTrip.getTravelStrategy() == null) {
            System.out.println("\nChưa chọn phương tiện di chuyển!");
            System.out.println("   Vui lòng chọn mục 1, 2 hoặc 3 để chọn phương tiện.");
            return;
        }
        
        currentTrip.displayTripInfo();
        
        if (currentTrip.getAccommodationStrategy() == null || currentTrip.getNights() == 0) {
            System.out.println("\nGợi ý: Chọn mục 4 để thêm chi phí chỗ ở vào chuyến đi!");
        }
    }
    
    private static void readTripsFromFile() {
        String filename = "trips.txt";
        List<Trip> trips = new ArrayList<>();
        
        System.out.println("\n╔═══════════════════════════════════════════════════════╗");
        System.out.println("║          ĐỌC DANH SÁCH CHUYẾN ĐI TỪ FILE             ║");
        System.out.println("╚═══════════════════════════════════════════════════════╝");
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            int lineNumber = 0;
            
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim();
                
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }
                
                String[] parts = line.split("\\s+");
                if (parts.length != 3) {
                    System.out.println("⚠️  Dòng " + lineNumber + " không hợp lệ (cần 3 giá trị): " + line);
                    continue;
                }
                
                try {
                    double distance = Double.parseDouble(parts[0]);
                    int passengers = Integer.parseInt(parts[1]);
                    int nights = Integer.parseInt(parts[2]);
                    trips.add(new Trip(distance, passengers, nights));
                } catch (NumberFormatException e) {
                    System.out.println("Cảnh báo: Dòng " + lineNumber + " có dữ liệu không hợp lệ: " + line);
                }
            }
            
            if (trips.isEmpty()) {
                System.out.println("Không có chuyến đi nào trong file!");
                return;
            }
            
            System.out.println("\nĐọc thành công " + trips.size() + " chuyến đi từ file!");
            System.out.println("\n╔═══════════════════════════════════════════════════════════════════════╗");
            System.out.println("║          SO SÁNH CHI PHÍ TOÀN CHUYẾN ĐI                              ║");
            System.out.println("╚═══════════════════════════════════════════════════════════════════════╝");
            
            for (int i = 0; i < trips.size(); i++) {
                Trip trip = trips.get(i);
                System.out.println("\n═════════════════════════════════════════════════════════════════════════");
                System.out.println("CHUYẾN ĐI #" + (i + 1) + ": " + trip.getDistance() + " km, " 
                                 + trip.getPassengers() + " người, " + trip.getNights() + " đêm");
                System.out.println("═════════════════════════════════════════════════════════════════════════");
                
                System.out.println("\nCHI PHÍ DI CHUYỂN:");
                
                trip.setTravelStrategy(new CarTravel());
                double carCost = trip.calculateTravelCost();
                System.out.printf("  Xe hơi        : %,15.2f VNĐ%n", carCost);
                
                trip.setTravelStrategy(new AirplaneTravel());
                double airCost = trip.calculateTravelCost();
                System.out.printf("  Máy bay       : %,15.2f VNĐ%n", airCost);
                
                trip.setTravelStrategy(new TrainTravel());
                double trainCost = trip.calculateTravelCost();
                System.out.printf("  Tàu hỏa       : %,15.2f VNĐ", trainCost);
                if (trip.getPassengers() >= 4) {
                    System.out.print(" (đã giảm 10% cho nhóm)");
                }
                System.out.println();
                
                System.out.println("\nCHI PHÍ CHỖ Ở (" + trip.getNights() + " đêm):");
                
                trip.setAccommodationStrategy(new BudgetHostel());
                double budgetHostelCost = trip.calculateAccommodationCost();
                System.out.printf("  Nhà nghỉ Bình dân      : %,15.2f VNĐ%n", budgetHostelCost);
                
                trip.setAccommodationStrategy(new LuxuryHostel());
                double luxuryHostelCost = trip.calculateAccommodationCost();
                System.out.printf("  Nhà nghỉ Cao cấp       : %,15.2f VNĐ%n", luxuryHostelCost);
                
                trip.setAccommodationStrategy(new BudgetHotel());
                double budgetHotelCost = trip.calculateAccommodationCost();
                System.out.printf("  Khách sạn Bình dân     : %,15.2f VNĐ%n", budgetHotelCost);
                
                trip.setAccommodationStrategy(new LuxuryHotel());
                double luxuryHotelCost = trip.calculateAccommodationCost();
                System.out.printf("  Khách sạn Cao cấp      : %,15.2f VNĐ", luxuryHotelCost);
                if (trip.getPassengers() >= 4) {
                    System.out.print(" (đã giảm 5% cho nhóm)");
                }
                System.out.println();
                
                System.out.println("\nTỔNG CHI PHÍ (Ví dụ: Xe hơi + Nhà nghỉ Bình dân):");
                System.out.printf("   %,.2f VNĐ (Di chuyển) + %,.2f VNĐ (Chỗ ở) = %,.2f VNĐ%n",
                    carCost, budgetHostelCost, carCost + budgetHostelCost);
            }
            
        } catch (IOException e) {
            System.out.println("Lỗi đọc file: " + e.getMessage());
            System.out.println("   Đảm bảo file 'trips.txt' tồn tại trong thư mục chương trình.");
        }
    }
    
    private static void displayGoodbye() {
        System.out.println("\n╔═════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                             ║");
        System.out.println("║        Cảm ơn bạn đã sử dụng ứng dụng!                     ║");
        System.out.println("║        Chúc bạn có chuyến đi vui vẻ!                       ║");
        System.out.println("║                                                             ║");
        System.out.println("╚═════════════════════════════════════════════════════════════╝");
    }
}
