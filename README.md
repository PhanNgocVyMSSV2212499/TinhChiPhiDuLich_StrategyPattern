# 🎯 Ứng dụng Tính toán Chi phí Du lịch

## Travel Cost Estimator - Strategy Pattern

[![Java](https://img.shields.io/badge/Java-8+-orange.svg)](https://www.oracle.com/java/)
[![Design Pattern](https://img.shields.io/badge/Pattern-Strategy-blue.svg)](https://refactoring.guru/design-patterns/strategy)
[![License](https://img.shields.io/badge/License-Educational-green.svg)]()

> Ứng dụng Java console sử dụng **Strategy Pattern** để tính toán chi phí du lịch linh hoạt với nhiều phương tiện di chuyển và loại hình chỗ ở khác nhau.

---

## 👨‍🎓 Thông tin sinh viên

- **MSSV:** 2212499
- **Họ tên:** Phan Ngọc Vy
- **Môn học:** Mẫu Kiểm Thử (Design Patterns & Testing)
- **Ngày:** Tháng 10/2025

---

## ✨ Tính năng

### 🚗 Chi phí Di chuyển (3 phương tiện)

- **Xe hơi** 🚗: `distance × 0.5 + 10 VNĐ` (phụ phí nhiên liệu)
- **Máy bay** ✈️: `(distance × 2.0 + 50) × passengers VNĐ` (thuế sân bay)
- **Tàu hỏa** 🚆: `distance × 0.8 × passengers VNĐ` (giảm 10% nếu ≥4 người)

### 🏨 Chi phí Chỗ ở (4 loại hình)

- **Nhà nghỉ Bình dân** 🏠: `100,000 VNĐ/đêm`
- **Nhà nghỉ Cao cấp** ⭐: `250,000 VNĐ/đêm`
- **Khách sạn Bình dân** 🏨: `300,000 VNĐ/đêm`
- **Khách sạn Cao cấp** ⭐⭐: `800,000 VNĐ/đêm` (giảm 5% nếu ≥4 người)

### 💰 Tính năng nâng cao

- ✅ Tính tổng chi phí toàn chuyến đi (di chuyển + chỗ ở)
- ✅ Thay đổi chiến lược trong runtime
- ✅ Đọc dữ liệu từ file `trips.txt`
- ✅ So sánh chi phí tất cả phương án

---

## 📂 Cấu trúc dự án

```
2212499_PhanNgocVy_TinhChiPhiDuLich_MTK/
├── Source/
│   ├── strategy/
│   │   ├── TravelStrategy.java          # Interface di chuyển
│   │   ├── CarTravel.java               # Xe hơi
│   │   ├── AirplaneTravel.java          # Máy bay
│   │   ├── TrainTravel.java             # Tàu hỏa
│   │   ├── AccommodationStrategy.java   # Interface chỗ ở
│   │   ├── BudgetHostel.java            # Nhà nghỉ bình dân
│   │   ├── LuxuryHostel.java            # Nhà nghỉ cao cấp
│   │   ├── BudgetHotel.java             # Khách sạn bình dân
│   │   └── LuxuryHotel.java             # Khách sạn cao cấp
│   ├── model/
│   │   └── Trip.java                    # Model chuyến đi
│   └── Main.java                        # Chương trình chính
├── ThucThi/
│   └── run.bat                          # Script tự động chạy
├── trips.txt                            # Dữ liệu mẫu
├── GitHub_Info.txt                      # Hướng dẫn chi tiết
└── README.md                            # File này
```

---

## 🚀 Hướng dẫn chạy

### Cách 1: Sử dụng file batch (Khuyến nghị)

```bash
cd ThucThi
run.bat
```

### Cách 2: Compile thủ công

```bash
# Compile
javac -encoding UTF-8 -d ThucThi/bin Source/strategy/*.java Source/model/*.java Source/Main.java

# Copy file dữ liệu
copy trips.txt ThucThi\bin\

# Chạy
cd ThucThi/bin
java Main
```

---

## 📖 Hướng dẫn sử dụng

1. **Nhập thông tin chuyến đi** (Mục 6)

   - Khoảng cách (km)
   - Số hành khách

2. **Chọn phương tiện** (Mục 1-3)

   - Xe hơi / Máy bay / Tàu hỏa

3. **Chọn chỗ ở** (Mục 4)

   - Nhập số đêm nghỉ
   - Chọn loại hình và tiêu chuẩn

4. **Xem tổng hợp** (Mục 5)

   - Chi phí di chuyển + chỗ ở

5. **So sánh từ file** (Mục 7)
   - Đọc danh sách từ `trips.txt`
   - So sánh tất cả phương án

---

## 🎨 Mẫu thiết kế Strategy Pattern

```
TravelStrategy (interface)          AccommodationStrategy (interface)
       ↑                                      ↑
       |                                      |
   ┌───┼───────┐                      ┌───────┼─────────┐
   |   |       |                      |       |         |
 Car Air Train                    Budget  Luxury   Budget  Luxury
                                  Hostel  Hostel   Hotel   Hotel

                    Trip (Context)
                 - distance
                 - passengers
                 - nights
                 - travelStrategy
                 - accommodationStrategy
                 + calculateTotalCost()
```

---

## 📝 Định dạng file trips.txt

```
# Format: <khoảng_cách> <số_người> <số_đêm>
50 1 2
200 4 3
1000 2 7
```

---

## 🎓 Kiến thức áp dụng

- ✅ **Strategy Pattern**: Đóng gói thuật toán, dễ mở rộng
- ✅ **SOLID Principles**: Single Responsibility, Open/Closed
- ✅ **Java OOP**: Interface, Inheritance, Polymorphism
- ✅ **File I/O**: Đọc/xử lý file text
- ✅ **Exception Handling**: Xử lý lỗi người dùng

---

## 📊 Ví dụ Output

```
╔═══════════════════════════════════════════════════════╗
║          THÔNG TIN CHUYẾN ĐI DU LỊCH                 ║
╠═══════════════════════════════════════════════════════╣
║ Phương tiện      : Tàu hỏa (Train) 🚆                ║
║ Khoảng cách      : 200.00 km                         ║
║ Số hành khách    : 4 người                           ║
║ Chi phí di chuyển: 576.00 VNĐ                        ║
║                                                       ║
║ Chỗ ở            : Khách sạn Cao cấp ⭐⭐⭐⭐⭐      ║
║ Số đêm           : 3 đêm                             ║
║ Chi phí chỗ ở    : 2,280,000.00 VNĐ                 ║
║                                                       ║
╠═══════════════════════════════════════════════════════╣
║ 💰 TỔNG CHI PHÍ  : 2,280,576.00 VNĐ                 ║
╚═══════════════════════════════════════════════════════╝
```

---

## 📞 Liên hệ

- **Email:** (2212499@dlu.edu.vn)
- **GitHub:** https://github.com/PhanNgocVyMSSV2212499

---

## 📄 License

Dự án này được tạo ra cho mục đích học tập. Bạn có thể tự do sử dụng và chỉnh sửa.

---

**🎉 Chúc bạn có chuyến đi vui vẻ!**
